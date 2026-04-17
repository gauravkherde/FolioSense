package com.portfoliocompass.repository

import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import com.portfoliocompass.database.dao.*
import com.portfoliocompass.database.entity.PortfolioUploadEntity
import com.portfoliocompass.model.*
import com.portfoliocompass.network.SupabaseRestService
import com.portfoliocompass.network.model.PortfolioStockRow
import com.portfoliocompass.network.model.PortfolioUploadInsert
import com.portfoliocompass.utils.*
import com.portfoliocompass.utils.Mappers.toDomain
import com.portfoliocompass.utils.Mappers.toEntity
import com.portfoliocompass.utils.Mappers.toInsert
import com.portfoliocompass.utils.Mappers.toUploadSummary
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PortfolioRepository @Inject constructor(
    private val restService: SupabaseRestService,
    private val uploadDao: PortfolioUploadDao,
    private val stockDao: StockDao,
    private val mfDao: MutualFundDao,
    private val session: SessionManager,
    private val gson: Gson
) {

    /** Observe local upload history (Room) — always-fresh LiveData source. */
    val uploadHistoryFlow: Flow<List<UploadSummary>> =
        uploadDao.getAllUploads().map { list -> list.map { it.toUploadSummary() } }

    // ─── Load upload history from Supabase & sync to Room ─────────────────

    suspend fun syncUploadHistory(): Result<List<UploadSummary>> {
        return try {
            val bearer = session.bearerToken()
            val res = restService.getUploadHistory(bearer)
            if (res.isSuccessful) {
                val rows = res.body() ?: emptyList()
                val entities = rows.map { r ->
                    PortfolioUploadEntity(
                        id                  = r.id,
                        userId              = r.userId,
                        filename            = r.filename,
                        uploadedAt          = r.uploadedAt,
                        netWorth            = r.netWorth ?: 0.0,
                        totalInvested       = r.totalInvested ?: 0.0,
                        totalPnl            = r.totalPnl ?: 0.0,
                        totalPnlPct         = r.totalPnlPct ?: 0.0,
                        diversificationScore = r.diversificationScore ?: 0.0,
                        summaryJson         = r.summary?.let { gson.toJson(it) }
                    )
                }
                uploadDao.insertUploads(entities)
                Result.Success(rows.map { it.toUploadSummary() })
            } else {
                // Fall back to Room cache
                val cached = uploadDao.getAllUploads()
                Result.Error("Failed to sync — using cached data")
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Network error", e)
        }
    }

    // ─── Load a full portfolio by upload ID ───────────────────────────────

    suspend fun loadPortfolio(uploadId: String): Result<Portfolio> {
        return try {
            // Try remote first
            val bearer = session.bearerToken()
            val stocksRes = restService.getStocksForUpload(bearer, "eq.$uploadId")
            val mfsRes    = restService.getMFsForUpload(bearer, "eq.$uploadId")
            val uploadRes = restService.getUploadById(bearer, "eq.$uploadId")

            if (stocksRes.isSuccessful && uploadRes.isSuccessful) {
                val stocks = (stocksRes.body() ?: emptyList()).map { it.toDomain() }
                val mfs    = (mfsRes.body() ?: emptyList()).map { it.toDomain() }

                // Recompute summary from stored upload row
                val uploadRow = uploadRes.body()?.firstOrNull()
                val netWorth    = uploadRow?.netWorth ?: stocks.sumOf { it.currentValue } + mfs.sumOf { it.currentValue }
                val totalInvested = uploadRow?.totalInvested ?: stocks.sumOf { it.investedValue } + mfs.sumOf { it.investedValue }
                val totalPnl    = uploadRow?.totalPnl ?: netWorth - totalInvested
                val pnlPct      = uploadRow?.totalPnlPct ?: if (totalInvested > 0) totalPnl / totalInvested * 100 else 0.0
                val divScore    = (uploadRow?.diversificationScore ?: diversificationScore(stocks).toDouble()).toInt()

                val fallbackSummary = Summary(
                    netWorth              = netWorth,
                    totalEquity           = stocks.sumOf { it.currentValue },
                    totalMfValue          = mfs.sumOf { it.currentValue },
                    totalInvested         = totalInvested,
                    totalUnrealizedPnl    = totalPnl,
                    totalUnrealizedPnlPct = pnlPct,
                    concentrationRisks    = concentrationRisk(stocks, mfs, netWorth),
                    diversificationScore  = divScore,
                    projection10yr        = projectedValue(netWorth),
                    timestamp             = uploadRow?.uploadedAt ?: "",
                    topGainers            = stocks.sortedByDescending { it.gainPct }.take(5),
                    topLosers             = stocks.sortedBy { it.gainPct }.take(5)
                )

                val summary = parseSummary(uploadRow?.summary) ?: fallbackSummary

                // Cache in Room
                stockDao.insertStocks(stocks.map { it.toEntity(uploadId) })
                mfDao.insertMFs(mfs.map { it.toEntity(uploadId) })

                Result.Success(Portfolio(stocks, mfs, summary))
            } else {
                loadPortfolioFromCache(uploadId)
            }
        } catch (e: Exception) {
            loadPortfolioFromCache(uploadId)
        }
    }

    private suspend fun loadPortfolioFromCache(uploadId: String): Result<Portfolio> {
        return try {
            val stocks  = stockDao.getStocksForUpload(uploadId).map { it.toDomain() }
            val mfs     = mfDao.getMFsForUpload(uploadId).map { it.toDomain() }
            val upload  = uploadDao.getUploadById(uploadId)
            if (stocks.isEmpty() && mfs.isEmpty() && upload == null)
                return Result.Error("No data found for this upload")

            val netWorth    = upload?.netWorth ?: stocks.sumOf { it.currentValue } + mfs.sumOf { it.currentValue }
            val totalInvested = upload?.totalInvested ?: stocks.sumOf { it.investedValue } + mfs.sumOf { it.investedValue }
            val totalPnl    = upload?.totalPnl ?: netWorth - totalInvested
            val pnlPct      = upload?.totalPnlPct ?: if (totalInvested > 0) totalPnl / totalInvested * 100 else 0.0

            val summary = Summary(
                netWorth              = netWorth,
                totalEquity           = stocks.sumOf { it.currentValue },
                totalMfValue          = mfs.sumOf { it.currentValue },
                totalInvested         = totalInvested,
                totalUnrealizedPnl    = totalPnl,
                totalUnrealizedPnlPct = pnlPct,
                concentrationRisks    = concentrationRisk(stocks, mfs, netWorth),
                diversificationScore  = (upload?.diversificationScore?.toInt()) ?: diversificationScore(stocks),
                projection10yr        = projectedValue(netWorth),
                timestamp             = upload?.uploadedAt ?: "",
                topGainers            = stocks.sortedByDescending { it.gainPct }.take(5),
                topLosers             = stocks.sortedBy { it.gainPct }.take(5)
            )
            Result.Success(Portfolio(stocks, mfs, summary))
        } catch (e: Exception) {
            Result.Error(e.message ?: "Cache error", e)
        }
    }

    // ─── Save newly parsed portfolio to Supabase + Room ───────────────────

    suspend fun savePortfolio(portfolio: Portfolio, filename: String): Result<String> {
        return try {
            val bearer = session.bearerToken()
            val userId = session.getUserId() ?: return Result.Error("Not authenticated")

            val insertPayload = PortfolioUploadInsert(
                userId               = userId,
                filename             = filename,
                netWorth             = portfolio.summary.netWorth,
                totalInvested        = portfolio.summary.totalInvested,
                totalPnl             = portfolio.summary.totalUnrealizedPnl,
                totalPnlPct          = portfolio.summary.totalUnrealizedPnlPct,
                diversificationScore = portfolio.summary.diversificationScore,
                summary              = toSummaryPayload(portfolio.summary)
            )
            val uploadRes = restService.insertUpload(bearer, insertPayload)
            if (!uploadRes.isSuccessful) return Result.Error("Failed to save upload: ${uploadRes.errorBody()?.string()}")

            val uploadId = uploadRes.body()?.firstOrNull()?.id
                ?: return Result.Error("Upload created but ID not returned")

            // Insert stocks
            if (portfolio.stocks.isNotEmpty()) {
                val stocksRes = restService.insertStocks(bearer, portfolio.stocks.map { it.toInsert(uploadId) })
                if (!stocksRes.isSuccessful) return Result.Error("Failed to save stocks")
            }

            // Insert mutual funds
            if (portfolio.mutualFunds.isNotEmpty()) {
                val mfsRes = restService.insertMFs(bearer, portfolio.mutualFunds.map { it.toInsert(uploadId) })
                if (!mfsRes.isSuccessful) return Result.Error("Failed to save mutual funds")
            }

            // Cache locally
            val entity = PortfolioUploadEntity(
                id = uploadId, userId = userId, filename = filename,
                uploadedAt = System.currentTimeMillis().toString(),
                netWorth = portfolio.summary.netWorth, totalInvested = portfolio.summary.totalInvested,
                totalPnl = portfolio.summary.totalUnrealizedPnl, totalPnlPct = portfolio.summary.totalUnrealizedPnlPct,
                diversificationScore = portfolio.summary.diversificationScore.toDouble(),
                summaryJson = gson.toJson(toSummaryPayload(portfolio.summary))
            )
            uploadDao.insertUpload(entity)
            stockDao.insertStocks(portfolio.stocks.map { it.toEntity(uploadId) })
            mfDao.insertMFs(portfolio.mutualFunds.map { it.toEntity(uploadId) })

            Result.Success(uploadId)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Save error", e)
        }
    }

    // ─── Delete upload ─────────────────────────────────────────────────────

    suspend fun deleteUpload(uploadId: String): Result<Unit> {
        return try {
            val bearer = session.bearerToken()
            restService.deleteUpload(bearer, "eq.$uploadId")
            uploadDao.deleteUpload(uploadId)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.message ?: "Delete error", e)
        }
    }

    private fun parseSummary(rawSummary: Any?): Summary? {
        if (rawSummary == null) return null
        return try {
            val dto = gson.fromJson(gson.toJson(rawSummary), SummaryDto::class.java)
            Summary(
                netWorth = dto.netWorth,
                totalEquity = dto.totalEquity,
                totalMfValue = dto.totalMfValue,
                totalInvested = dto.totalInvested,
                totalUnrealizedPnl = dto.totalUnrealizedPnl,
                totalUnrealizedPnlPct = dto.totalUnrealizedPnlPct,
                concentrationRisks = dto.concentrationRisks.map {
                    ConcentrationRisk(
                        type = if (it.type == "sector") RiskType.sector else RiskType.asset,
                        name = it.name,
                        pct = it.pct,
                        level = if (it.level == "high") RiskLevel.high else RiskLevel.medium
                    )
                },
                diversificationScore = dto.diversificationScore,
                projection10yr = Projection(
                    cagrPct = dto.projection10yr.cagrPct,
                    benchmarkCagrPct = dto.projection10yr.benchmarkCagrPct,
                    data = dto.projection10yr.data.map { ProjectionPoint(it.year, it.portfolio, it.benchmark) }
                ),
                timestamp = dto.timestamp,
                topGainers = dto.topGainers.map { it.toDomain() },
                topLosers = dto.topLosers.map { it.toDomain() }
            )
        } catch (_: Exception) {
            null
        }
    }

    private fun toSummaryPayload(summary: Summary): Map<String, Any?> {
        return mapOf(
            "net_worth" to summary.netWorth,
            "total_equity" to summary.totalEquity,
            "total_mf_value" to summary.totalMfValue,
            "total_invested" to summary.totalInvested,
            "total_unrealized_pnl" to summary.totalUnrealizedPnl,
            "total_unrealized_pnl_pct" to summary.totalUnrealizedPnlPct,
            "concentration_risks" to summary.concentrationRisks.map {
                mapOf(
                    "type" to it.type.name,
                    "name" to it.name,
                    "pct" to it.pct,
                    "level" to it.level.name
                )
            },
            "diversification_score" to summary.diversificationScore,
            "projection_10yr" to mapOf(
                "cagr_pct" to summary.projection10yr.cagrPct,
                "benchmark_cagr_pct" to summary.projection10yr.benchmarkCagrPct,
                "data" to summary.projection10yr.data.map {
                    mapOf(
                        "year" to it.year,
                        "portfolio" to it.portfolio,
                        "benchmark" to it.benchmark
                    )
                }
            ),
            "timestamp" to summary.timestamp,
            "top_gainers" to summary.topGainers.map { toStockPayload(it) },
            "top_losers" to summary.topLosers.map { toStockPayload(it) }
        )
    }

    private fun toStockPayload(stock: Stock): Map<String, Any?> {
        return mapOf(
            "ticker" to stock.ticker,
            "isin" to stock.isin,
            "quantity" to stock.quantity,
            "avg_price" to stock.avgPrice,
            "sector" to stock.sector,
            "current_price" to stock.currentPrice,
            "current_value" to stock.currentValue,
            "invested_value" to stock.investedValue,
            "gain_pct" to stock.gainPct,
            "unrealized_pnl" to stock.unrealizedPnl,
            "rsi" to stock.rsi,
            "signal" to stock.signal.name,
            "quantity_long_term" to stock.quantityLongTerm
        )
    }

    private data class SummaryDto(
        @SerializedName("net_worth") val netWorth: Double,
        @SerializedName("total_equity") val totalEquity: Double,
        @SerializedName("total_mf_value") val totalMfValue: Double,
        @SerializedName("total_invested") val totalInvested: Double,
        @SerializedName("total_unrealized_pnl") val totalUnrealizedPnl: Double,
        @SerializedName("total_unrealized_pnl_pct") val totalUnrealizedPnlPct: Double,
        @SerializedName("concentration_risks") val concentrationRisks: List<ConcentrationRiskDto>,
        @SerializedName("diversification_score") val diversificationScore: Int,
        @SerializedName("projection_10yr") val projection10yr: ProjectionDto,
        val timestamp: String,
        @SerializedName("top_gainers") val topGainers: List<PortfolioStockRow>,
        @SerializedName("top_losers") val topLosers: List<PortfolioStockRow>
    )

    private data class ConcentrationRiskDto(
        val type: String,
        val name: String,
        val pct: Double,
        val level: String
    )

    private data class ProjectionDto(
        @SerializedName("cagr_pct") val cagrPct: Double,
        @SerializedName("benchmark_cagr_pct") val benchmarkCagrPct: Double,
        val data: List<ProjectionPointDto>
    )

    private data class ProjectionPointDto(
        val year: Int,
        val portfolio: Long,
        val benchmark: Long
    )
}
