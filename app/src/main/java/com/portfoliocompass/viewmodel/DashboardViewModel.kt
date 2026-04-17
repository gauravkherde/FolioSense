package com.portfoliocompass.viewmodel

import androidx.lifecycle.*
import com.portfoliocompass.model.*
import com.portfoliocompass.repository.PortfolioRepository
import com.portfoliocompass.repository.PriceRepository
import com.portfoliocompass.utils.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.*
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val portfolioRepo: PortfolioRepository,
    private val priceRepo: PriceRepository
) : ViewModel() {

    private val _portfolio    = MutableLiveData<Portfolio?>()
    val portfolio: LiveData<Portfolio?> = _portfolio

    private val _livePrices   = MutableLiveData<Map<String, LivePrice>>()
    val livePrices: LiveData<Map<String, LivePrice>> = _livePrices

    private val _isLoading    = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _isPriceLoading = MutableLiveData(false)
    val isPriceLoading: LiveData<Boolean> = _isPriceLoading

    private val _error        = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _lastPriceRefresh = MutableLiveData<Long?>()
    val lastPriceRefresh: LiveData<Long?> = _lastPriceRefresh

    /** Live-updated stocks with prices applied */
    val liveStocks: LiveData<List<Stock>> = MediatorLiveData<List<Stock>>().apply {
        fun compute() {
            val stocks = _portfolio.value?.stocks ?: return
            val prices = _livePrices.value ?: emptyMap()
            value = stocks.map { s ->
                val live = prices[s.ticker] ?: return@map s
                val curVal    = live.price * s.quantity
                val invVal    = s.avgPrice * s.quantity
                val pnl       = curVal - invVal
                val gainPct   = if (invVal > 0) pnl / invVal * 100 else 0.0
                val (rsi, sig) = computeRsiFromGain(gainPct)
                s.copy(currentPrice = live.price, currentValue = curVal.round2(),
                       unrealizedPnl = pnl.round2(), gainPct = gainPct.round2(),
                       rsi = rsi, signal = sig)
            }
        }
        addSource(_portfolio)   { compute() }
        addSource(_livePrices)  { compute() }
    }

    /** Aggregate live dashboard summary */
    val liveSummary: LiveData<DashboardSummary> = MediatorLiveData<DashboardSummary>().apply {
        fun compute() {
            val portfolio = _portfolio.value ?: return
            val stocks    = liveStocks.value ?: portfolio.stocks
            val prices    = _livePrices.value ?: emptyMap()

            val liveEquity  = stocks.sumOf { it.currentValue }
            val liveMF      = portfolio.summary.totalMfValue
            val liveNW      = liveEquity + liveMF
            val totalInv    = stocks.sumOf { it.avgPrice * it.quantity } + portfolio.mutualFunds.sumOf { it.investedValue }
            val livePnl     = liveNW - totalInv
            val livePnlPct  = if (totalInv > 0) livePnl / totalInv * 100 else 0.0

            val prevEquity  = stocks.sumOf { s ->
                val prev = prices[s.ticker]?.previousClose ?: s.currentPrice
                prev * s.quantity
            }

            value = DashboardSummary(
                netWorth              = liveNW,
                totalInvested         = totalInv,
                unrealizedPnl         = livePnl,
                unrealizedPnlPct      = livePnlPct,
                totalEquity           = liveEquity,
                totalMf               = liveMF,
                previousEquityValue   = prevEquity,
                diversificationScore  = portfolio.summary.diversificationScore
            )
        }
        addSource(_portfolio)  { compute() }
        addSource(liveStocks)  { compute() }
        addSource(_livePrices) { compute() }
    }

    private var priceRefreshJob: Job? = null

    fun loadPortfolio(uploadId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            when (val res = portfolioRepo.loadPortfolio(uploadId)) {
                is Result.Success -> {
                    _portfolio.value = res.data
                    startPriceRefreshLoop(res.data.stocks.map { it.ticker })
                }
                is Result.Error   -> _error.value = res.message
                else -> {}
            }
            _isLoading.value = false
        }
    }

    private fun startPriceRefreshLoop(symbols: List<String>) {
        if (symbols.isEmpty()) return
        priceRefreshJob?.cancel()
        priceRefreshJob = viewModelScope.launch {
            while (isActive) {
                refreshPrices(symbols)
                delay(3 * 60 * 1000L) // refresh every 3 min (matches web app)
            }
        }
    }

    fun refreshPrices() {
        val symbols = _portfolio.value?.stocks?.map { it.ticker } ?: return
        viewModelScope.launch { refreshPrices(symbols) }
    }

    private suspend fun refreshPrices(symbols: List<String>) {
        _isPriceLoading.value = true
        when (val res = priceRepo.fetchPrices(symbols)) {
            is Result.Success -> {
                _livePrices.value = res.data
                _lastPriceRefresh.value = System.currentTimeMillis()
            }
            else -> {}
        }
        _isPriceLoading.value = false
    }

    fun clearError() { _error.value = null }

    override fun onCleared() {
        priceRefreshJob?.cancel()
        super.onCleared()
    }
}

data class DashboardSummary(
    val netWorth: Double,
    val totalInvested: Double,
    val unrealizedPnl: Double,
    val unrealizedPnlPct: Double,
    val totalEquity: Double,
    val totalMf: Double,
    val previousEquityValue: Double,
    val diversificationScore: Int
)
