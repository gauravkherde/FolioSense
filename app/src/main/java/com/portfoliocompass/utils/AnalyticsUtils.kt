package com.portfoliocompass.utils

import com.portfoliocompass.model.*
import kotlin.math.*

// ─── NIFTY 50 benchmark data ─────────────────────────────────────────────────
val NIFTY50_ANNUAL_RETURNS = mapOf(
    2015 to -4.1, 2016 to 3.0, 2017 to 28.6, 2018 to 3.2, 2019 to 12.0,
    2020 to 14.9, 2021 to 24.1, 2022 to 4.3, 2023 to 20.0, 2024 to 8.8, 2025 to 2.5
)
const val NIFTY50_CAGR_5Y  = 12.8
const val NIFTY50_CAGR_10Y = 11.2

// ─── RSI heuristic ───────────────────────────────────────────────────────────

/**
 * Compute a proxy RSI and signal from gain percentage.
 * Mirrors the web app's computeRsiFromGain().
 */
fun computeRsiFromGain(gainPct: Double): Pair<Double, SignalType> {
    val rsi = max(0.0, min(100.0, 50.0 + gainPct * 0.4))
    val signal = when {
        rsi > 70 -> SignalType.Sell
        rsi < 30 -> SignalType.Buy
        else     -> SignalType.Hold
    }
    return Pair((rsi * 10.0).roundTo1() / 10.0, signal)
}

private fun Double.roundTo1() = (this * 10.0).roundToInt() / 10.0
private fun Double.roundToInt() = (this + 0.5).toInt()

// ─── CAGR ─────────────────────────────────────────────────────────────────────

fun computeCAGR(begin: Double, end: Double, years: Double): Double {
    if (begin <= 0 || years <= 0) return 0.0
    return (end / begin).pow(1.0 / years) * 100.0 - 100.0
}

// ─── Volatility (annualized std dev) ─────────────────────────────────────────

fun computeVolatility(stocks: List<Stock>): Double {
    if (stocks.size < 2) return 0.0
    val returns = stocks.map { it.gainPct / 100.0 }
    val mean = returns.average()
    val variance = returns.map { (it - mean).pow(2) }.average()
    return sqrt(variance) * sqrt(12.0) * 100.0
}

// ─── Max Drawdown ─────────────────────────────────────────────────────────────

fun computeMaxDrawdown(stocks: List<Stock>): Double {
    if (stocks.isEmpty()) return 0.0
    val totalValue = stocks.sumOf { it.currentValue }
    if (totalValue == 0.0) return 0.0
    val weightedDD = stocks.sumOf { s ->
        if (s.gainPct < 0) abs(s.gainPct) * (s.currentValue / totalValue) else 0.0
    }
    val sorted = stocks.sortedBy { it.gainPct }
    var peak = 0.0; var maxDD = 0.0; var cumulative = 0.0
    for (s in sorted) {
        cumulative += s.currentValue
        if (cumulative > peak) peak = cumulative
        val dd = if (peak > 0) (peak - cumulative) / peak * 100.0 else 0.0
        if (dd > maxDD) maxDD = dd
    }
    return max(maxDD, weightedDD)
}

// ─── Sharpe Ratio ─────────────────────────────────────────────────────────────

fun computeSharpeRatio(stocks: List<Stock>, riskFreeRate: Double = 6.5): Double {
    if (stocks.size < 2) return 0.0
    val totalInvested = stocks.sumOf { it.investedValue }
    val totalCurrent  = stocks.sumOf { it.currentValue }
    val portfolioReturn = if (totalInvested > 0) (totalCurrent - totalInvested) / totalInvested * 100.0 else 0.0
    val vol = computeVolatility(stocks)
    return if (vol == 0.0) 0.0 else (portfolioReturn - riskFreeRate) / vol
}

// ─── XIRR (Newton-Raphson + bisection fallback) ───────────────────────────────

data class CashFlow(val dateMs: Long, val amount: Double)

private fun xnpv(rate: Double, flows: List<CashFlow>): Double {
    val d0 = flows[0].dateMs.toDouble()
    return flows.sumOf { cf ->
        val years = (cf.dateMs - d0) / (365.25 * 86_400_000.0)
        cf.amount / (1 + rate).pow(years)
    }
}

private fun xnpvDeriv(rate: Double, flows: List<CashFlow>): Double {
    val d0 = flows[0].dateMs.toDouble()
    return flows.sumOf { cf ->
        val years = (cf.dateMs - d0) / (365.25 * 86_400_000.0)
        (-years * cf.amount) / (1 + rate).pow(years + 1)
    }
}

fun computeXIRR(flows: List<CashFlow>, guess: Double = 0.1): Double? {
    if (flows.size < 2) return null
    var rate = guess
    repeat(100) {
        val f = xnpv(rate, flows)
        val df = xnpvDeriv(rate, flows)
        if (abs(df) < 1e-12) return@repeat
        val next = rate - f / df
        if (abs(next - rate) < 1e-7) { rate = next; return rate }
        rate = next.coerceIn(-0.99, 10.0)
    }
    // Bisection fallback
    var lo = -0.5; var hi = 5.0
    repeat(200) {
        val mid = (lo + hi) / 2.0
        val v = xnpv(mid, flows)
        if (abs(v) < 1e-7) { lo = mid; hi = mid; return@repeat }
        if (v > 0) lo = mid else hi = mid
    }
    return (lo + hi) / 2.0
}

fun computePortfolioXIRR(stocks: List<Stock>, mfs: List<MutualFund>): Double? {
    val now = System.currentTimeMillis()
    val oneYearAgo = now - (365.25 * 86_400_000.0).toLong()
    val flows = mutableListOf<CashFlow>()
    stocks.forEach { flows.add(CashFlow(oneYearAgo, -it.investedValue)) }
    mfs.forEach    { flows.add(CashFlow(oneYearAgo, -it.investedValue)) }
    val totalCurrent = stocks.sumOf { it.currentValue } + mfs.sumOf { it.currentValue }
    flows.add(CashFlow(now, totalCurrent))
    return computeXIRR(flows)
}

// ─── Full Advanced Metrics ────────────────────────────────────────────────────

fun computeAdvancedMetrics(stocks: List<Stock>, mfs: List<MutualFund>): AdvancedMetrics {
    val totalInvested = stocks.sumOf { it.investedValue } + mfs.sumOf { it.investedValue }
    val totalCurrent  = stocks.sumOf { it.currentValue }  + mfs.sumOf { it.currentValue }
    val xirr          = computePortfolioXIRR(stocks, mfs)
    val cagr          = computeCAGR(totalInvested, totalCurrent, 1.0)
    val volatility    = computeVolatility(stocks)
    val maxDrawdown   = computeMaxDrawdown(stocks)
    val sharpe        = computeSharpeRatio(stocks)
    val portReturn    = if (totalInvested > 0) (totalCurrent - totalInvested) / totalInvested * 100.0 else 0.0
    val alpha         = portReturn - NIFTY50_CAGR_5Y
    return AdvancedMetrics(xirr, cagr, volatility, maxDrawdown, sharpe, NIFTY50_CAGR_5Y, NIFTY50_CAGR_10Y, alpha)
}

// ─── Concentration Risk ───────────────────────────────────────────────────────

fun concentrationRisk(stocks: List<Stock>, mfs: List<MutualFund>, netWorth: Double): List<ConcentrationRisk> {
    if (netWorth <= 0) return emptyList()
    val risks = mutableListOf<ConcentrationRisk>()
    stocks.forEach { s ->
        val pct = s.currentValue / netWorth * 100.0
        if (pct > 15) risks.add(ConcentrationRisk(RiskType.asset, s.ticker, pct.round2(), if (pct > 25) RiskLevel.high else RiskLevel.medium))
    }
    val sectorTotals = mutableMapOf<String, Double>()
    stocks.forEach { sectorTotals[it.sector] = (sectorTotals[it.sector] ?: 0.0) + it.currentValue }
    sectorTotals.forEach { (sector, v) ->
        val pct = v / netWorth * 100.0
        if (pct > 15) risks.add(ConcentrationRisk(RiskType.sector, sector, pct.round2(), if (pct > 30) RiskLevel.high else RiskLevel.medium))
    }
    return risks
}

// ─── Diversification Score ───────────────────────────────────────────────────

fun diversificationScore(stocks: List<Stock>): Int {
    if (stocks.isEmpty()) return 0
    val sectors = stocks.map { it.sector }.toSet()
    val sectorScore = min(sectors.size * 12, 60)
    val stockScore  = min(stocks.size * 4, 40)
    return min(sectorScore + stockScore, 100)
}

// ─── 10-Year Projection ───────────────────────────────────────────────────────

fun projectedValue(netWorth: Double, cagr: Double = 0.12, benchmarkCagr: Double = 0.10, years: Int = 10): Projection {
    val data = (1..years).map { y ->
        ProjectionPoint(y, (netWorth * (1 + cagr).pow(y.toDouble())).toLong(),
            (netWorth * (1 + benchmarkCagr).pow(y.toDouble())).toLong())
    }
    return Projection(cagr * 100, benchmarkCagr * 100, data)
}

// ─── Insights Engine ──────────────────────────────────────────────────────────

fun generateInsights(
    stocks: List<Stock>,
    mfs: List<MutualFund>,
    concentrationRisks: List<ConcentrationRisk>,
    diversificationScore: Int,
    netWorth: Double
): List<Insight> {
    val insights = mutableListOf<Insight>()
    if (stocks.isEmpty() && mfs.isEmpty()) return insights

    val totalEquity = stocks.sumOf { it.currentValue }
    val totalMF     = mfs.sumOf { it.currentValue }
    val equityPct   = if (netWorth > 0) totalEquity / netWorth * 100 else 0.0
    val mfPct       = if (netWorth > 0) totalMF / netWorth * 100 else 0.0

    // Sector analysis
    val sectorMap = mutableMapOf<String, Double>()
    stocks.forEach { sectorMap[it.sector] = (sectorMap[it.sector] ?: 0.0) + it.currentValue }
    sectorMap.forEach { (sector, v) ->
        val pct = v / netWorth * 100
        when {
            pct > 40 -> insights.add(Insight(InsightCategory.risk, "Heavy $sector overexposure",
                "${"%.1f".format(pct)}% of portfolio in $sector — extreme concentration.", InsightSeverity.high))
            pct > 25 -> insights.add(Insight(InsightCategory.risk, "$sector sector overweight",
                "${"%.1f".format(pct)}% in $sector. Consider trimming below 20%.", InsightSeverity.medium))
        }
    }

    // Concentration
    concentrationRisks.filter { it.level == RiskLevel.high }.forEach { r ->
        insights.add(Insight(InsightCategory.risk, "High concentration in ${r.name}",
            "${r.name} is ${r.pct}% of portfolio — single-point risk.", InsightSeverity.high))
    }

    // Big losers
    val bigLosers = stocks.filter { it.gainPct < -25 }
    val losers    = stocks.filter { it.gainPct < -10 }
    if (bigLosers.isNotEmpty()) {
        val names = bigLosers.joinToString { "${it.ticker} (${"%.1f".format(it.gainPct)}%)" }
        insights.add(Insight(InsightCategory.risk, "${bigLosers.size} stock(s) down >25%",
            "$names — review fundamentals or consider tax-loss harvesting.", InsightSeverity.high))
    } else if (losers.isNotEmpty()) {
        val totalLoss = losers.sumOf { abs(it.unrealizedPnl) }
        insights.add(Insight(InsightCategory.risk, "${losers.size} stock(s) down >10%",
            "Unrealized losses of ${totalLoss.toIndianRupee()} — monitor closely.", InsightSeverity.medium))
    }

    // Winners
    val winners = stocks.filter { it.gainPct > 25 }
    if (winners.isNotEmpty()) {
        val top = winners.take(3).joinToString { "${it.ticker} (+${"%.1f".format(it.gainPct)}%)" }
        insights.add(Insight(InsightCategory.strength, "${winners.size} stock(s) up >25%",
            "Top performers: $top. Consider booking partial profits.", InsightSeverity.low))
    }

    // Diversification
    when {
        diversificationScore >= 70 -> insights.add(Insight(InsightCategory.strength, "Well diversified portfolio",
            "Score $diversificationScore/100 with ${sectorMap.size} sectors and ${stocks.size} stocks.", InsightSeverity.low))
        diversificationScore >= 40 -> insights.add(Insight(InsightCategory.suggestion, "Moderate diversification",
            "Score $diversificationScore/100. Add more ${if (sectorMap.size < 5) "sectors" else "stocks"}.", InsightSeverity.medium))
        else -> insights.add(Insight(InsightCategory.risk, "Poor diversification",
            "Score $diversificationScore/100. Only ${sectorMap.size} sector(s). High unsystematic risk.", InsightSeverity.high))
    }

    // Asset allocation
    when {
        equityPct > 90 -> insights.add(Insight(InsightCategory.suggestion, "100% equity exposure",
            "No mutual fund allocation. Add debt/hybrid MFs for stability.", InsightSeverity.medium))
        mfPct > 80 -> insights.add(Insight(InsightCategory.suggestion, "MF-heavy allocation",
            "${"%.0f".format(mfPct)}% in mutual funds. Consider direct equity for alpha.", InsightSeverity.low))
        else -> insights.add(Insight(InsightCategory.strength, "Balanced asset allocation",
            "Equity ${"%.0f".format(equityPct)}% / MF ${"%.0f".format(mfPct)}% — good mix.", InsightSeverity.low))
    }

    // LTCG opportunity
    val ltStocks = stocks.filter { it.quantityLongTerm > 0 && it.gainPct > 10 }
    if (ltStocks.isNotEmpty()) {
        val ltGains = ltStocks.sumOf { it.unrealizedPnl * (it.quantityLongTerm / it.quantity) }
        if (ltGains > 100_000) {
            insights.add(Insight(InsightCategory.suggestion, "LTCG tax harvesting opportunity",
                "${ltGains.toIndianRupee()} long-term gains across ${ltStocks.size} stocks. First ₹1.25L exempt.", InsightSeverity.medium))
        }
    }

    // Tiny positions
    val tinyHoldings = stocks.filter { it.currentValue / netWorth * 100 < 1 }
    if (tinyHoldings.size > 3) {
        insights.add(Insight(InsightCategory.suggestion, "${tinyHoldings.size} tiny positions (<1%)",
            "Small positions add complexity. Consider consolidating into conviction picks.", InsightSeverity.low))
    }

    // RSI signals
    val overbought = stocks.filter { it.rsi != null && it.rsi > 70 }
    val oversold   = stocks.filter { it.rsi != null && it.rsi < 30 }
    if (overbought.isNotEmpty()) insights.add(Insight(InsightCategory.suggestion, "${overbought.size} overbought stock(s)",
        "${overbought.map { it.ticker }.joinToString()} showing RSI > 70 — may pull back.", InsightSeverity.medium))
    if (oversold.isNotEmpty()) insights.add(Insight(InsightCategory.suggestion, "${oversold.size} oversold stock(s)",
        "${oversold.map { it.ticker }.joinToString()} showing RSI < 30 — potential buying opportunity.", InsightSeverity.medium))

    val sevOrder = mapOf(InsightSeverity.high to 0, InsightSeverity.medium to 1, InsightSeverity.low to 2)
    val catOrder = mapOf(InsightCategory.risk to 0, InsightCategory.suggestion to 1, InsightCategory.strength to 2)
    return insights.sortedWith(compareBy({ catOrder[it.category] }, { sevOrder[it.severity] }))
}
