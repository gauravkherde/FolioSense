package com.portfoliocompass.ui.fragments

import android.graphics.Color
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.portfoliocompass.R
import com.portfoliocompass.databinding.FragmentAnalyticsBinding
import com.portfoliocompass.utils.NIFTY50_ANNUAL_RETURNS
import com.portfoliocompass.utils.toPercent
import com.portfoliocompass.viewmodel.AnalyticsViewModel
import com.portfoliocompass.viewmodel.DashboardViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlin.math.max
import kotlin.math.min

@AndroidEntryPoint
class AnalyticsFragment : Fragment() {

    private var _binding: FragmentAnalyticsBinding? = null
    private val binding get() = _binding!!

    private val dashboardVm: DashboardViewModel by activityViewModels()
    private val analyticsVm: AnalyticsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAnalyticsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCharts()
        setupObservers()
    }

    private fun setupObservers() {
        // Trigger compute when we have both portfolio and live stocks
        dashboardVm.portfolio.observe(viewLifecycleOwner) { portfolio ->
            portfolio ?: return@observe
            val liveStocks = dashboardVm.liveStocks.value ?: portfolio.stocks
            analyticsVm.computeWithLiveStocks(liveStocks, portfolio)
        }
        dashboardVm.liveStocks.observe(viewLifecycleOwner) { liveStocks ->
            val portfolio = dashboardVm.portfolio.value ?: return@observe
            analyticsVm.computeWithLiveStocks(liveStocks, portfolio)
        }

        analyticsVm.metrics.observe(viewLifecycleOwner) { m ->
            m ?: return@observe
            // Metric cards
            binding.tvXirr.text        = if (m.xirr != null) "${"%.2f".format(m.xirr * 100)}%" else "N/A"
            binding.tvCagr.text        = "${"%.2f".format(m.cagr)}%"
            binding.tvVolatility.text  = "${"%.2f".format(m.volatility)}%"
            binding.tvMaxDrawdown.text = "${"%.2f".format(m.maxDrawdown)}%"
            binding.tvSharpe.text      = "${"%.2f".format(m.sharpeRatio)}"

            // Alpha vs benchmark
            val alphaColor = if (m.alpha >= 0) requireContext().getColor(R.color.gain_color)
                             else requireContext().getColor(R.color.loss_color)
            binding.tvAlpha.text = "${if (m.alpha >= 0) "+" else ""}${"%.2f".format(m.alpha)}%"
            binding.tvAlpha.setTextColor(alphaColor)
            binding.tvPortReturn.text  = "${"%.1f".format(m.cagr)}%"
            binding.tvNifty5y.text     = "${m.niftyCAGR5Y}%"
            binding.tvNifty10y.text    = "${m.niftyCAGR10Y}%"

            // Radar chart
            updateRadarChart(m.cagr, m.volatility, m.maxDrawdown, m.sharpeRatio, m.alpha)
        }

        // NIFTY annual returns bar chart (static data)
        updateNiftyBarChart()
    }

    private fun setupCharts() {
        // NIFTY Bar chart setup
        binding.barChartNifty.apply {
            description.isEnabled = false
            legend.isEnabled = false
            setTouchEnabled(false)
            xAxis.position = XAxis.XAxisPosition.BOTTOM
            xAxis.textColor = Color.GRAY
            xAxis.textSize = 9f
            axisLeft.textColor = Color.GRAY
            axisRight.isEnabled = false
            axisLeft.setDrawGridLines(true)
        }
        // Radar chart setup
        binding.radarChart.apply {
            description.isEnabled = false
            webColor = Color.GRAY
            webColorInner = Color.GRAY
            webAlpha = 100
        }
    }

    private fun updateNiftyBarChart() {
        val sorted = NIFTY50_ANNUAL_RETURNS.entries.sortedBy { it.key }
        val entries = sorted.mapIndexed { i, (_, v) -> BarEntry(i.toFloat(), v.toFloat()) }
        val colors  = entries.map {
            if (it.y >= 0) requireContext().getColor(R.color.gain_color)
            else requireContext().getColor(R.color.loss_color)
        }
        val ds = BarDataSet(entries, "NIFTY 50 Annual Returns").apply {
            this.colors = colors
            valueTextSize = 7f
            valueTextColor = Color.GRAY
        }
        binding.barChartNifty.apply {
            data = BarData(ds)
            xAxis.valueFormatter = IndexAxisValueFormatter(sorted.map { it.key.toString() }.toTypedArray())
            xAxis.labelRotationAngle = -45f
            invalidate()
        }
    }

    private fun updateRadarChart(cagr: Double, volatility: Double, maxDD: Double, sharpe: Double, alpha: Double) {
        fun norm(v: Double, lo: Double, hi: Double) = max(0f, min(100f, ((v - lo) / (hi - lo) * 100).toFloat()))
        val entries = listOf(
            RadarEntry(norm(cagr,       -20.0, 50.0)),
            RadarEntry(norm(100 - volatility, 0.0, 100.0)),
            RadarEntry(norm(100 - maxDD, 0.0, 100.0)),
            RadarEntry(norm(sharpe,      -1.0, 3.0)),
            RadarEntry(norm(alpha,       -20.0, 30.0))
        )
        val ds = RadarDataSet(entries, "Portfolio Health").apply {
            color = requireContext().getColor(R.color.primary)
            fillColor = requireContext().getColor(R.color.primary)
            setDrawFilled(true)
            fillAlpha = 50
            lineWidth = 2f
            valueTextSize = 0f
        }
        binding.radarChart.apply {
            data = RadarData(ds)
            yAxis.setDrawLabels(false)
            xAxis.valueFormatter = IndexAxisValueFormatter(arrayOf("Returns","Stability","Drawdown","Sharpe","Alpha"))
            xAxis.textColor = Color.GRAY
            invalidate()
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
