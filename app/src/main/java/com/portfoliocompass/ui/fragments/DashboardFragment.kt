package com.portfoliocompass.ui.fragments

import android.graphics.Color
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.navArgs
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.portfoliocompass.R
import com.portfoliocompass.databinding.FragmentDashboardBinding
import com.portfoliocompass.model.Portfolio
import com.portfoliocompass.ui.adapters.StockAdapter
import com.portfoliocompass.ui.adapters.MFAdapter
import com.portfoliocompass.utils.*
import com.portfoliocompass.viewmodel.DashboardViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DashboardViewModel by viewModels()

    private lateinit var stockAdapter: StockAdapter
    private lateinit var mfAdapter: MFAdapter

    // uploadId comes from HistoryFragment via safeArgs bundle
    private var uploadId: String? = null
    private var filename: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        uploadId = arguments?.getString("uploadId")
        filename = arguments?.getString("filename") ?: ""
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapters()
        setupObservers()
        setupSwipeRefresh()
        setupProjectionChart()

        uploadId?.let { viewModel.loadPortfolio(it) }
    }

    private fun setupAdapters() {
        stockAdapter = StockAdapter()
        mfAdapter    = MFAdapter()
        binding.rvStocks.adapter = stockAdapter
        binding.rvMFs.adapter    = mfAdapter
    }

    private fun setupObservers() {
        viewModel.isLoading.observe(viewLifecycleOwner) { loading ->
            binding.shimmerLayout.visibility = if (loading) View.VISIBLE else View.GONE
            binding.scrollContent.visibility = if (loading) View.GONE   else View.VISIBLE
            if (loading) binding.shimmerLayout.startShimmer()
            else         binding.shimmerLayout.stopShimmer()
        }

        viewModel.error.observe(viewLifecycleOwner) { err ->
            if (!err.isNullOrBlank()) {
                binding.tvError.visibility = View.VISIBLE
                binding.tvError.text = err
            } else {
                binding.tvError.visibility = View.GONE
            }
        }

        viewModel.liveSummary.observe(viewLifecycleOwner) { s ->
            binding.tvNetWorth.text     = s.netWorth.toIndianRupee()
            binding.tvTotalInvested.text = s.totalInvested.toIndianRupee()
            binding.tvPnl.text          = s.unrealizedPnl.toIndianRupee(showSign = true)
            binding.tvPnlPct.text       = s.unrealizedPnlPct.toPercent()
            binding.tvEquity.text       = s.totalEquity.toIndianRupee()
            binding.tvMF.text           = s.totalMf.toIndianRupee()

            val pnlColor = if (s.unrealizedPnl >= 0) requireContext().getColor(R.color.gain_color)
                           else requireContext().getColor(R.color.loss_color)
            binding.tvPnl.setTextColor(pnlColor)
            binding.tvPnlPct.setTextColor(pnlColor)

            // Portfolio change bar (equity vs prev close)
            val dayChange    = s.totalEquity - s.previousEquityValue
            val dayChangePct = if (s.previousEquityValue > 0) dayChange / s.previousEquityValue * 100 else 0.0
            val arrow = if (dayChange >= 0) "▲" else "▼"
            val barColor = if (dayChange >= 0) requireContext().getColor(R.color.gain_color) else requireContext().getColor(R.color.loss_color)
            binding.tvDayChange.text = "$arrow ${dayChange.toIndianRupee(showSign = true)} (${"%.2f".format(dayChangePct)}%) today"
            binding.tvDayChange.setTextColor(barColor)

            // Diversification score bar
            binding.tvDivScore.text = "${s.diversificationScore}/100"
            binding.progressDivScore.progress = s.diversificationScore
        }

        viewModel.liveStocks.observe(viewLifecycleOwner) { stocks ->
            stockAdapter.submitList(stocks)
            binding.tvStocksCount.text = "${stocks.size} stocks"

            // Top Gainers & Losers
            val sorted = stocks.sortedByDescending { it.gainPct }
            updateTopMovers(sorted.take(5), sorted.takeLast(5).reversed())
        }

        viewModel.portfolio.observe(viewLifecycleOwner) { portfolio ->
            portfolio ?: return@observe
            mfAdapter.submitList(portfolio.mutualFunds)
            binding.tvMFCount.text = "${portfolio.mutualFunds.size} funds"

            // Allocation donut
            updateAllocationChart(portfolio)

            // Projection line chart
            updateProjectionChart(portfolio)

            // Risk alerts
            val risks = portfolio.summary.concentrationRisks
            if (risks.isNotEmpty()) {
                binding.cardRiskAlerts.visibility = View.VISIBLE
                binding.tvRiskAlerts.text = risks.joinToString("\n") { risk ->
                    "⚠ ${risk.name}: ${risk.pct}% ${if (risk.level.name == "high") "(HIGH)" else "(medium)"}"
                }
            } else {
                binding.cardRiskAlerts.visibility = View.GONE
            }
        }

        viewModel.isPriceLoading.observe(viewLifecycleOwner) { loading ->
            binding.ivPriceRefreshIndicator.visibility = if (loading) View.VISIBLE else View.GONE
        }

        viewModel.lastPriceRefresh.observe(viewLifecycleOwner) { ts ->
            if (ts != null) {
                val mins = ((System.currentTimeMillis() - ts) / 60_000).toInt()
                binding.tvPriceRefreshTime.text = if (mins == 0) "Prices updated just now"
                                                  else "Prices updated ${mins}m ago"
            }
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.refreshPrices()
            binding.swipeRefresh.isRefreshing = false
        }
    }

    private fun setupProjectionChart() {
        binding.lineChartProjection.apply {
            description.isEnabled = false
            legend.isEnabled = true
            setTouchEnabled(true)
            isDragEnabled = true
            setScaleEnabled(true)
            xAxis.position = XAxis.XAxisPosition.BOTTOM
            xAxis.textColor = Color.GRAY
            axisLeft.textColor = Color.GRAY
            axisRight.isEnabled = false
        }
    }

    private fun updateAllocationChart(portfolio: Portfolio) {
        val equity = portfolio.summary.totalEquity.toFloat()
        val mf     = portfolio.summary.totalMfValue.toFloat()
        val total  = equity + mf
        if (total == 0f) return

        val entries = listOf(
            com.github.mikephil.charting.data.PieEntry(equity / total * 100, "Equity"),
            com.github.mikephil.charting.data.PieEntry(mf    / total * 100, "Mutual Funds")
        )
        val dataSet = com.github.mikephil.charting.data.PieDataSet(entries, "").apply {
            colors = listOf(
                requireContext().getColor(R.color.chart_blue),
                requireContext().getColor(R.color.chart_green)
            )
            valueTextColor = Color.WHITE
            valueTextSize = 11f
        }
        binding.pieChartAllocation.apply {
            data = com.github.mikephil.charting.data.PieData(dataSet)
            holeRadius = 55f
            setHoleColor(Color.TRANSPARENT)
            description.isEnabled = false
            legend.textColor = Color.GRAY
            invalidate()
        }
    }

    private fun updateProjectionChart(portfolio: Portfolio) {
        val proj = portfolio.summary.projection10yr
        val portEntries = proj.data.mapIndexed { i, p ->
            Entry(i.toFloat(), p.portfolio.toFloat())
        }
        val benchEntries = proj.data.mapIndexed { i, p ->
            Entry(i.toFloat(), p.benchmark.toFloat())
        }
        val portDs = LineDataSet(portEntries, "Your Portfolio").apply {
            color = requireContext().getColor(R.color.primary)
            setCircleColor(requireContext().getColor(R.color.primary))
            lineWidth = 2f; circleRadius = 3f
            valueTextSize = 0f
        }
        val benchDs = LineDataSet(benchEntries, "NIFTY 50 (10%)").apply {
            color = requireContext().getColor(R.color.chart_blue)
            setCircleColor(requireContext().getColor(R.color.chart_blue))
            lineWidth = 2f; circleRadius = 3f
            valueTextSize = 0f
            enableDashedLine(10f, 5f, 0f)
        }
        binding.lineChartProjection.apply {
            data = LineData(portDs, benchDs)
            xAxis.valueFormatter = IndexAxisValueFormatter(proj.data.map { "Yr ${it.year}" }.toTypedArray())
            invalidate()
        }
    }

    private fun updateTopMovers(gainers: List<com.portfoliocompass.model.Stock>,
                                losers: List<com.portfoliocompass.model.Stock>) {
        binding.tvGainers.text = gainers.joinToString("\n") {
            "${it.ticker}  ${it.gainPct.toPercent()}"
        }.ifBlank { "—" }
        binding.tvLosers.text = losers.joinToString("\n") {
            "${it.ticker}  ${it.gainPct.toPercent()}"
        }.ifBlank { "—" }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
