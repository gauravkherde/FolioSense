package com.portfoliocompass.viewmodel

import androidx.lifecycle.*
import com.portfoliocompass.model.*
import com.portfoliocompass.repository.PortfolioRepository
import com.portfoliocompass.utils.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

// ─── Analytics ViewModel ──────────────────────────────────────────────────────

@HiltViewModel
class AnalyticsViewModel @Inject constructor() : ViewModel() {

    private val _metrics = MutableLiveData<AdvancedMetrics?>()
    val metrics: LiveData<AdvancedMetrics?> = _metrics

    private val _insights = MutableLiveData<List<Insight>>()
    val insights: LiveData<List<Insight>> = _insights

    fun compute(portfolio: Portfolio) {
        viewModelScope.launch {
            // Advanced metrics
            _metrics.value = computeAdvancedMetrics(portfolio.stocks, portfolio.mutualFunds)

            // Insights engine
            _insights.value = generateInsights(
                stocks               = portfolio.stocks,
                mfs                  = portfolio.mutualFunds,
                concentrationRisks   = portfolio.summary.concentrationRisks,
                diversificationScore = portfolio.summary.diversificationScore,
                netWorth             = portfolio.summary.netWorth
            )
        }
    }

    fun computeWithLiveStocks(liveStocks: List<Stock>, portfolio: Portfolio) {
        viewModelScope.launch {
            val updatedPortfolio = portfolio.copy(stocks = liveStocks)
            _metrics.value  = computeAdvancedMetrics(liveStocks, portfolio.mutualFunds)
            _insights.value = generateInsights(
                stocks               = liveStocks,
                mfs                  = portfolio.mutualFunds,
                concentrationRisks   = concentrationRisk(liveStocks, portfolio.mutualFunds, portfolio.summary.netWorth),
                diversificationScore = portfolio.summary.diversificationScore,
                netWorth             = portfolio.summary.netWorth
            )
        }
    }
}

// ─── Comparison ViewModel ─────────────────────────────────────────────────────

@HiltViewModel
class ComparisonViewModel @Inject constructor(
    private val portfolioRepo: PortfolioRepository
) : ViewModel() {

    private val _portfolioA   = MutableLiveData<Portfolio?>()
    val portfolioA: LiveData<Portfolio?> = _portfolioA

    private val _portfolioB   = MutableLiveData<Portfolio?>()
    val portfolioB: LiveData<Portfolio?> = _portfolioB

    private val _isLoadingA   = MutableLiveData(false)
    val isLoadingA: LiveData<Boolean> = _isLoadingA

    private val _isLoadingB   = MutableLiveData(false)
    val isLoadingB: LiveData<Boolean> = _isLoadingB

    private val _errorA       = MutableLiveData<String?>()
    val errorA: LiveData<String?> = _errorA

    private val _errorB       = MutableLiveData<String?>()
    val errorB: LiveData<String?> = _errorB

    val comparisonDiff: LiveData<ComparisonResult?> = MediatorLiveData<ComparisonResult?>().apply {
        fun compute() {
            val a = _portfolioA.value ?: return
            val b = _portfolioB.value ?: return
            value = buildDiff(a, b)
        }
        addSource(_portfolioA) { compute() }
        addSource(_portfolioB) { compute() }
    }

    fun loadPortfolioA(uploadId: String) {
        viewModelScope.launch {
            _isLoadingA.value = true
            when (val res = portfolioRepo.loadPortfolio(uploadId)) {
                is Result.Success -> _portfolioA.value = res.data
                is Result.Error   -> _errorA.value = res.message
                else -> {}
            }
            _isLoadingA.value = false
        }
    }

    fun loadPortfolioB(uploadId: String) {
        viewModelScope.launch {
            _isLoadingB.value = true
            when (val res = portfolioRepo.loadPortfolio(uploadId)) {
                is Result.Success -> _portfolioB.value = res.data
                is Result.Error   -> _errorB.value = res.message
                else -> {}
            }
            _isLoadingB.value = false
        }
    }

    private fun buildDiff(a: Portfolio, b: Portfolio): ComparisonResult {
        val stockDiffs = mutableListOf<StockDiff>()
        val aMap = a.stocks.associateBy { it.ticker }
        val bMap = b.stocks.associateBy { it.ticker }

        for ((ticker, bs) in bMap) {
            val as_ = aMap[ticker]
            if (as_ == null) {
                stockDiffs.add(StockDiff(ticker, bs.sector, 0.0, bs.currentValue, bs.currentValue, 0.0, bs.gainPct, "added"))
            } else {
                val diff = bs.currentValue - as_.currentValue
                if (Math.abs(diff) > 0.01) {
                    stockDiffs.add(StockDiff(ticker, bs.sector, as_.currentValue, bs.currentValue, diff, as_.gainPct, bs.gainPct, "changed"))
                }
            }
        }
        for ((ticker, as_) in aMap) {
            if (!bMap.containsKey(ticker)) {
                stockDiffs.add(StockDiff(ticker, as_.sector, as_.currentValue, 0.0, -as_.currentValue, as_.gainPct, 0.0, "removed"))
            }
        }
        stockDiffs.sortByDescending { Math.abs(it.valueDiff) }

        val mfDiffs = mutableListOf<MFDiff>()
        val aMfMap = a.mutualFunds.associateBy { it.fundName }
        val bMfMap = b.mutualFunds.associateBy { it.fundName }
        for ((name, bm) in bMfMap) {
            val am = aMfMap[name]
            if (am == null) mfDiffs.add(MFDiff(name, 0.0, bm.currentValue, bm.currentValue, "added"))
            else { val d = bm.currentValue - am.currentValue; if (Math.abs(d) > 0.01) mfDiffs.add(MFDiff(name, am.currentValue, bm.currentValue, d, "changed")) }
        }
        for ((name, am) in aMfMap) {
            if (!bMfMap.containsKey(name)) mfDiffs.add(MFDiff(name, am.currentValue, 0.0, -am.currentValue, "removed"))
        }
        mfDiffs.sortByDescending { Math.abs(it.valueDiff) }

        return ComparisonResult(
            netWorthA = a.summary.netWorth, netWorthB = b.summary.netWorth,
            pnlA = a.summary.totalUnrealizedPnl, pnlB = b.summary.totalUnrealizedPnl,
            pnlPctA = a.summary.totalUnrealizedPnlPct, pnlPctB = b.summary.totalUnrealizedPnlPct,
            divScoreA = a.summary.diversificationScore, divScoreB = b.summary.diversificationScore,
            stockDiffs = stockDiffs, mfDiffs = mfDiffs
        )
    }
}

data class StockDiff(
    val ticker: String, val sector: String,
    val oldValue: Double, val newValue: Double, val valueDiff: Double,
    val oldGain: Double, val newGain: Double, val status: String
)

data class MFDiff(
    val fundName: String,
    val oldValue: Double, val newValue: Double, val valueDiff: Double,
    val status: String
)

data class ComparisonResult(
    val netWorthA: Double, val netWorthB: Double,
    val pnlA: Double, val pnlB: Double,
    val pnlPctA: Double, val pnlPctB: Double,
    val divScoreA: Int, val divScoreB: Int,
    val stockDiffs: List<StockDiff>,
    val mfDiffs: List<MFDiff>
)
