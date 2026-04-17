package com.portfoliocompass.utils

import com.google.gson.Gson
import com.portfoliocompass.database.entity.*
import com.portfoliocompass.model.*
import com.portfoliocompass.network.model.*
import java.util.UUID

object Mappers {

    // ─── API row → domain model ────────────────────────────────────────────

    fun PortfolioStockRow.toDomain() = Stock(
        ticker          = ticker,
        isin            = isin ?: "",
        quantity        = quantity ?: 0.0,
        avgPrice        = avgPrice ?: 0.0,
        sector          = sector ?: "Unknown",
        currentPrice    = currentPrice ?: 0.0,
        currentValue    = currentValue ?: 0.0,
        investedValue   = investedValue ?: 0.0,
        gainPct         = gainPct ?: 0.0,
        unrealizedPnl   = unrealizedPnl ?: 0.0,
        rsi             = rsi,
        signal          = when (signal) { "Buy" -> SignalType.Buy; "Sell" -> SignalType.Sell; else -> SignalType.Hold },
        quantityLongTerm = quantityLongTerm ?: 0.0
    )

    fun PortfolioMFRow.toDomain() = MutualFund(
        fundName       = fundName,
        isin           = isin ?: "",
        instrumentType = instrumentType ?: "Unknown",
        quantity       = quantity ?: 0.0,
        avgPrice       = avgPrice ?: 0.0,
        currentNav     = currentNav ?: 0.0,
        investedValue  = investedValue ?: 0.0,
        currentValue   = currentValue ?: 0.0,
        gainPct        = gainPct ?: 0.0,
        unrealizedPnl  = unrealizedPnl ?: 0.0
    )

    fun PortfolioUploadRow.toUploadSummary() = UploadSummary(
        id                  = id,
        filename            = filename,
        uploadedAt          = uploadedAt,
        netWorth            = netWorth ?: 0.0,
        totalInvested       = totalInvested ?: 0.0,
        totalPnl            = totalPnl ?: 0.0,
        totalPnlPct         = totalPnlPct ?: 0.0,
        diversificationScore = diversificationScore ?: 0.0
    )

    // ─── DB entity → domain model ──────────────────────────────────────────

    fun StockEntity.toDomain() = Stock(
        ticker          = ticker,
        isin            = isin ?: "",
        quantity        = quantity,
        avgPrice        = avgPrice,
        sector          = sector ?: "Unknown",
        currentPrice    = currentPrice,
        currentValue    = currentValue,
        investedValue   = investedValue,
        gainPct         = gainPct,
        unrealizedPnl   = unrealizedPnl,
        rsi             = rsi,
        signal          = when (signal) { "Buy" -> SignalType.Buy; "Sell" -> SignalType.Sell; else -> SignalType.Hold },
        quantityLongTerm = quantityLongTerm
    )

    fun MutualFundEntity.toDomain() = MutualFund(
        fundName       = fundName,
        isin           = isin ?: "",
        instrumentType = instrumentType ?: "Unknown",
        quantity       = quantity,
        avgPrice       = avgPrice,
        currentNav     = currentNav,
        investedValue  = investedValue,
        currentValue   = currentValue,
        gainPct        = gainPct,
        unrealizedPnl  = unrealizedPnl
    )

    fun PortfolioUploadEntity.toUploadSummary() = UploadSummary(
        id                  = id,
        filename            = filename,
        uploadedAt          = uploadedAt,
        netWorth            = netWorth,
        totalInvested       = totalInvested,
        totalPnl            = totalPnl,
        totalPnlPct         = totalPnlPct,
        diversificationScore = diversificationScore
    )

    // ─── domain model → DB entity ──────────────────────────────────────────

    fun Stock.toEntity(uploadId: String) = StockEntity(
        id             = UUID.randomUUID().toString(),
        uploadId       = uploadId,
        ticker         = ticker,
        isin           = isin,
        sector         = sector,
        quantity       = quantity,
        avgPrice       = avgPrice,
        currentPrice   = currentPrice,
        currentValue   = currentValue,
        investedValue  = investedValue,
        gainPct        = gainPct,
        unrealizedPnl  = unrealizedPnl,
        rsi            = rsi,
        signal         = signal.name,
        quantityLongTerm = quantityLongTerm
    )

    fun MutualFund.toEntity(uploadId: String) = MutualFundEntity(
        id             = UUID.randomUUID().toString(),
        uploadId       = uploadId,
        fundName       = fundName,
        isin           = isin,
        instrumentType = instrumentType,
        quantity       = quantity,
        avgPrice       = avgPrice,
        currentNav     = currentNav,
        currentValue   = currentValue,
        investedValue  = investedValue,
        gainPct        = gainPct,
        unrealizedPnl  = unrealizedPnl
    )

    // ─── domain model → insert payload ────────────────────────────────────

    fun Stock.toInsert(uploadId: String) = PortfolioStockInsert(
        uploadId       = uploadId,
        ticker         = ticker,
        isin           = isin,
        sector         = sector,
        quantity       = quantity,
        avgPrice       = avgPrice,
        currentPrice   = currentPrice,
        currentValue   = currentValue,
        investedValue  = investedValue,
        gainPct        = gainPct,
        unrealizedPnl  = unrealizedPnl,
        rsi            = rsi,
        signal         = signal.name,
        quantityLongTerm = quantityLongTerm
    )

    fun MutualFund.toInsert(uploadId: String) = PortfolioMFInsert(
        uploadId       = uploadId,
        fundName       = fundName,
        isin           = isin,
        instrumentType = instrumentType,
        quantity       = quantity,
        avgPrice       = avgPrice,
        currentNav     = currentNav,
        currentValue   = currentValue,
        investedValue  = investedValue,
        gainPct        = gainPct,
        unrealizedPnl  = unrealizedPnl
    )

    // ─── Parsed Excel → domain Stock/MutualFund ─────────────────────────────

    fun ParsedEquity.toDomain(): Stock {
        val currentVal  = quantity * currentPrice
        val investedVal = quantity * avgPrice
        val gPct = if (gainPct != 0.0) gainPct
                   else if (investedVal > 0) (currentVal - investedVal) / investedVal * 100 else 0.0
        val pnl  = if (unrealizedPnl != 0.0) unrealizedPnl else (currentVal - investedVal)
        val (rsi, sig) = computeRsiFromGain(gPct)
        return Stock(
            ticker           = ticker,
            isin             = isin,
            quantity         = quantity,
            avgPrice         = avgPrice,
            sector           = sector,
            currentPrice     = currentPrice,
            currentValue     = currentVal.round2(),
            investedValue    = investedVal.round2(),
            gainPct          = gPct.round2(),
            unrealizedPnl    = pnl.round2(),
            rsi              = rsi,
            signal           = sig,
            quantityLongTerm = quantityLongTerm
        )
    }

    fun ParsedMF.toDomain(): MutualFund {
        val currentVal  = quantity * currentNav
        val investedVal = quantity * avgPrice
        val gPct = if (gainPct != 0.0) gainPct
                   else if (investedVal > 0) (currentVal - investedVal) / investedVal * 100 else 0.0
        val pnl  = if (unrealizedPnl != 0.0) unrealizedPnl else (currentVal - investedVal)
        return MutualFund(
            fundName       = fundName,
            isin           = isin,
            instrumentType = instrumentType,
            quantity       = quantity,
            avgPrice       = avgPrice,
            currentNav     = currentNav,
            investedValue  = investedVal.round2(),
            currentValue   = currentVal.round2(),
            gainPct        = gPct.round2(),
            unrealizedPnl  = pnl.round2()
        )
    }

    // ─── Build full Portfolio from parsed data ─────────────────────────────

    fun buildPortfolio(stocks: List<Stock>, mfs: List<MutualFund>): Portfolio {
        val netWorth    = stocks.sumOf { it.currentValue } + mfs.sumOf { it.currentValue }
        val totalInvested = stocks.sumOf { it.investedValue } + mfs.sumOf { it.investedValue }
        val totalPnl    = netWorth - totalInvested
        val pnlPct      = if (totalInvested > 0) totalPnl / totalInvested * 100 else 0.0
        val divScore    = diversificationScore(stocks)
        val conc        = concentrationRisk(stocks, mfs, netWorth)
        val projection  = projectedValue(netWorth)
        val sorted      = stocks.sortedByDescending { it.gainPct }
        val summary = Summary(
            netWorth                = netWorth.round2(),
            totalEquity             = stocks.sumOf { it.currentValue }.round2(),
            totalMfValue            = mfs.sumOf { it.currentValue }.round2(),
            totalInvested           = totalInvested.round2(),
            totalUnrealizedPnl      = totalPnl.round2(),
            totalUnrealizedPnlPct   = pnlPct.round2(),
            concentrationRisks      = conc,
            diversificationScore    = divScore,
            projection10yr          = projection,
            timestamp               = System.currentTimeMillis().toString(),
            topGainers              = sorted.take(5),
            topLosers               = sorted.takeLast(5).reversed()
        )
        return Portfolio(stocks, mfs, summary)
    }
}
