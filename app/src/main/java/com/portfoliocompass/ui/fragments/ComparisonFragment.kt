package com.portfoliocompass.ui.fragments

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.portfoliocompass.R
import com.portfoliocompass.databinding.FragmentComparisonBinding
import com.portfoliocompass.model.UploadSummary
import com.portfoliocompass.ui.adapters.ComparisonDiffAdapter
import com.portfoliocompass.utils.toIndianRupee
import com.portfoliocompass.utils.toPercent
import com.portfoliocompass.viewmodel.ComparisonViewModel
import com.portfoliocompass.viewmodel.HistoryViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ComparisonFragment : Fragment() {

    private var _binding: FragmentComparisonBinding? = null
    private val binding get() = _binding!!
    private val compVm: ComparisonViewModel by viewModels()
    private val historyVm: HistoryViewModel by viewModels()
    private lateinit var diffAdapter: ComparisonDiffAdapter

    private var uploadListA: List<UploadSummary> = emptyList()
    private var uploadListB: List<UploadSummary> = emptyList()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentComparisonBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        diffAdapter = ComparisonDiffAdapter()
        binding.rvDiffs.adapter = diffAdapter

        historyVm.uploadHistory.observe(viewLifecycleOwner) { list ->
            uploadListA = list; uploadListB = list
            setupSpinners(list)
        }
        historyVm.syncHistory()

        binding.btnCompare.setOnClickListener {
            val posA = binding.spinnerA.selectedItemPosition
            val posB = binding.spinnerB.selectedItemPosition
            if (posA < 0 || posB < 0 || uploadListA.isEmpty()) return@setOnClickListener
            val idA = uploadListA.getOrNull(posA)?.id ?: return@setOnClickListener
            val idB = uploadListB.getOrNull(posB)?.id ?: return@setOnClickListener
            if (idA == idB) {
                binding.tvError.visibility = View.VISIBLE
                binding.tvError.text = "Please select two different uploads to compare."
                return@setOnClickListener
            }
            binding.tvError.visibility = View.GONE
            compVm.loadPortfolioA(idA)
            compVm.loadPortfolioB(idB)
        }

        compVm.isLoadingA.observe(viewLifecycleOwner) { binding.progressA.visibility = if (it) View.VISIBLE else View.GONE }
        compVm.isLoadingB.observe(viewLifecycleOwner) { binding.progressB.visibility = if (it) View.VISIBLE else View.GONE }

        compVm.comparisonDiff.observe(viewLifecycleOwner) { result ->
            result ?: return@observe
            binding.compareResults.visibility = View.VISIBLE
            binding.tvNwA.text  = result.netWorthA.toIndianRupee()
            binding.tvNwB.text  = result.netWorthB.toIndianRupee()
            binding.tvPnlA.text = result.pnlA.toIndianRupee(showSign = true)
            binding.tvPnlB.text = result.pnlB.toIndianRupee(showSign = true)
            binding.tvPnlPctA.text = result.pnlPctA.toPercent()
            binding.tvPnlPctB.text = result.pnlPctB.toPercent()
            binding.tvDivA.text = "${result.divScoreA}/100"
            binding.tvDivB.text = "${result.divScoreB}/100"
            val netWorthDiff = result.netWorthB - result.netWorthA
            binding.tvNetWorthDiff.text = netWorthDiff.toIndianRupee(showSign = true)
            binding.tvNetWorthDiff.setTextColor(
                requireContext().getColor(if (netWorthDiff >= 0) R.color.gain_color else R.color.loss_color)
            )
            diffAdapter.submitList(result.stockDiffs + result.mfDiffs.map {
                com.portfoliocompass.viewmodel.StockDiff(it.fundName, "MF", it.oldValue, it.newValue, it.valueDiff, 0.0, 0.0, it.status)
            })
        }
    }

    private fun setupSpinners(list: List<UploadSummary>) {
        val names = list.map { it.filename }
        val adapterA = android.widget.ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, names)
        val adapterB = android.widget.ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, names)
        adapterA.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        adapterB.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerA.adapter = adapterA
        binding.spinnerB.adapter = adapterB
        if (list.size >= 2) binding.spinnerB.setSelection(1)
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
