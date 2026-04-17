package com.portfoliocompass.repository

import com.portfoliocompass.database.dao.PriceCacheDao
import com.portfoliocompass.database.entity.PriceCacheEntity
import com.portfoliocompass.model.LivePrice
import com.portfoliocompass.network.SupabaseEdgeFunctionService
import com.portfoliocompass.network.model.FetchPricesRequest
import com.portfoliocompass.utils.Result
import com.portfoliocompass.utils.SessionManager
import javax.inject.Inject
import javax.inject.Singleton

private const val CACHE_TTL_MS = 2 * 60 * 1000L // 2 minutes (matches web app)

@Singleton
class PriceRepository @Inject constructor(
    private val edgeService: SupabaseEdgeFunctionService,
    private val priceCacheDao: PriceCacheDao,
    private val session: SessionManager
) {

    /**
     * Fetch live prices for a list of stock symbols.
     * Checks local Room cache first; only fetches stale/missing from edge function.
     */
    suspend fun fetchPrices(symbols: List<String>): Result<Map<String, LivePrice>> {
        if (symbols.isEmpty()) return Result.Success(emptyMap())

        val result = mutableMapOf<String, LivePrice>()
        val stale  = mutableListOf<String>()
        val now    = System.currentTimeMillis()

        // Check Room cache
        val cached = priceCacheDao.getPrices(symbols)
        val cachedMap = cached.associateBy { it.symbol }

        for (sym in symbols) {
            val entry = cachedMap[sym]
            if (entry != null && (now - entry.updatedAt) < CACHE_TTL_MS) {
                result[sym] = entry.toLivePrice()
            } else {
                stale.add(sym)
            }
        }

        if (stale.isEmpty()) return Result.Success(result)

        // Fetch stale symbols from edge function
        return try {
            val bearer = session.bearerToken()
            val res = edgeService.fetchPrices(bearer, FetchPricesRequest(stale))
            if (res.isSuccessful) {
                val fetched = res.body()?.prices ?: emptyMap()
                for ((sym, dto) in fetched) {
                    val price = LivePrice(dto.price, dto.previousClose, dto.changePct, dto.updatedAt, dto.source)
                    result[sym] = price
                    // Persist to local cache
                    priceCacheDao.upsertPrice(
                        PriceCacheEntity(
                            symbol       = sym,
                            price        = dto.price,
                            previousClose = dto.previousClose,
                            changePct    = dto.changePct,
                            updatedAt    = now,
                            source       = dto.source
                        )
                    )
                }
                // Clean up stale entries older than 1 day
                priceCacheDao.deleteStale(now - 24 * 60 * 60 * 1000L)
                Result.Success(result)
            } else {
                // Return whatever we have from cache
                Result.Success(result)
            }
        } catch (e: Exception) {
            // Network failed — return cached data
            Result.Success(result)
        }
    }

    private fun PriceCacheEntity.toLivePrice() = LivePrice(
        price         = price,
        previousClose = previousClose,
        changePct     = changePct,
        updatedAt     = updatedAt.toString(),
        source        = source
    )
}
