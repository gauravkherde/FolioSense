package com.portfoliocompass.ui.fragments

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.view.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.portfoliocompass.R
import com.portfoliocompass.databinding.FragmentUploadBinding
import com.portfoliocompass.viewmodel.ParseUploadState
import com.portfoliocompass.viewmodel.SaveUploadState
import com.portfoliocompass.viewmodel.UploadViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class UploadFragment : Fragment() {

    private var _binding: FragmentUploadBinding? = null
    private val binding get() = _binding!!
    private val viewModel: UploadViewModel by viewModels()

    private val filePicker = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val uri = result.data?.data ?: return@registerForActivityResult
            val name = getFilename(uri)
            binding.tvSelectedFile.text = name
            binding.tvSelectedFile.visibility = View.VISIBLE
            viewModel.parseExcel(uri, name)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentUploadBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnPickFile.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
                type = "*/*"
                putExtra(Intent.EXTRA_MIME_TYPES, arrayOf(
                    "application/vnd.ms-excel",
                    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
                    "application/octet-stream"
                ))
            }
            filePicker.launch(Intent.createChooser(intent, "Select Portfolio Excel"))
        }

        binding.btnSave.setOnClickListener { viewModel.savePendingPortfolio() }

        binding.btnCancel.setOnClickListener {
            viewModel.clearParseState()
            findNavController().popBackStack()
        }

        viewModel.parseState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is ParseUploadState.Loading -> {
                    binding.progressParse.visibility = View.VISIBLE
                    binding.parseResult.visibility   = View.GONE
                    binding.tvParseError.visibility  = View.GONE
                }
                is ParseUploadState.Parsed -> {
                    binding.progressParse.visibility = View.GONE
                    binding.parseResult.visibility   = View.VISIBLE
                    binding.tvParseError.visibility  = View.GONE
                    val p = state.portfolio
                    binding.tvParsedStocks.text  = "${p.stocks.size} stocks detected"
                    binding.tvParsedMFs.text     = "${p.mutualFunds.size} mutual funds detected"
                    binding.tvParsedBroker.text  = "Broker: ${state.broker}"
                    binding.tvParsedNW.text      = "Net Worth: ₹${"%,.0f".format(p.summary.netWorth)}"
                    binding.btnSave.isEnabled = true
                }
                is ParseUploadState.Error -> {
                    binding.progressParse.visibility = View.GONE
                    binding.parseResult.visibility   = View.GONE
                    binding.tvParseError.visibility  = View.VISIBLE
                    binding.tvParseError.text        = state.message
                    binding.btnSave.isEnabled = false
                }
                else -> {
                    binding.progressParse.visibility = View.GONE
                    binding.btnSave.isEnabled = false
                }
            }
        }

        viewModel.saveState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is SaveUploadState.Loading -> {
                    binding.btnSave.isEnabled = false
                    binding.progressSave.visibility = View.VISIBLE
                }
                is SaveUploadState.Success -> {
                    binding.progressSave.visibility = View.GONE
                    viewModel.clearSaveState()
                    viewModel.clearParseState()
                    // Navigate to the newly saved dashboard
                    val bundle = Bundle().apply { putString("uploadId", state.uploadId) }
                    findNavController().navigate(R.id.action_uploadFragment_to_dashboardFragment, bundle)
                }
                is SaveUploadState.Error -> {
                    binding.progressSave.visibility = View.GONE
                    binding.btnSave.isEnabled = true
                    binding.tvParseError.visibility = View.VISIBLE
                    binding.tvParseError.text = "Save failed: ${state.message}"
                    viewModel.clearSaveState()
                }
                else -> {
                    binding.progressSave.visibility = View.GONE
                }
            }
        }
    }

    private fun getFilename(uri: Uri): String {
        var name = "portfolio.xlsx"
        requireContext().contentResolver.query(uri, null, null, null, null)?.use { cursor ->
            val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (cursor.moveToFirst() && idx >= 0) name = cursor.getString(idx)
        }
        return name
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
