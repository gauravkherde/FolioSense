package com.portfoliocompass.ui.fragments

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import com.portfoliocompass.databinding.FragmentInsightsBinding
import com.portfoliocompass.ui.adapters.InsightAdapter
import com.portfoliocompass.viewmodel.AnalyticsViewModel
import com.portfoliocompass.viewmodel.DashboardViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class InsightsFragment : Fragment() {

    private var _binding: FragmentInsightsBinding? = null
    private val binding get() = _binding!!
    private val dashboardVm: DashboardViewModel by activityViewModels()
    private val analyticsVm: AnalyticsViewModel by viewModels()
    private lateinit var adapter: InsightAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentInsightsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = InsightAdapter()
        binding.rvInsights.adapter = adapter

        dashboardVm.portfolio.observe(viewLifecycleOwner) { portfolio ->
            portfolio ?: return@observe
            val live = dashboardVm.liveStocks.value ?: portfolio.stocks
            analyticsVm.computeWithLiveStocks(live, portfolio)
        }
        dashboardVm.liveStocks.observe(viewLifecycleOwner) { live ->
            val p = dashboardVm.portfolio.value ?: return@observe
            analyticsVm.computeWithLiveStocks(live, p)
        }

        analyticsVm.insights.observe(viewLifecycleOwner) { insights ->
            adapter.submitList(insights)
            binding.tvInsightCount.text = "${insights.size} insights"
            binding.emptyState.visibility = if (insights.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
