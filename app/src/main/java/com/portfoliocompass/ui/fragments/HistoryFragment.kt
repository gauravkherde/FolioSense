package com.portfoliocompass.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.portfoliocompass.R
import com.portfoliocompass.databinding.FragmentHistoryBinding
import com.portfoliocompass.model.UploadSummary
import com.portfoliocompass.ui.adapters.HistoryAdapter
import com.portfoliocompass.viewmodel.DeleteState
import com.portfoliocompass.viewmodel.HistoryViewModel
import com.portfoliocompass.viewmodel.SyncState
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HistoryViewModel by viewModels()
    private lateinit var adapter: HistoryAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupObservers()
        setupSwipeRefresh()

        viewModel.syncHistory() // initial sync
    }

    private fun setupRecyclerView() {
        adapter = HistoryAdapter(
            onItemClick = { upload ->
                findNavController().navigate(
                    R.id.action_historyFragment_to_dashboardFragment,
                    bundleOf("uploadId" to upload.id, "filename" to upload.filename)
                )
            },
            onDeleteClick = { upload -> confirmDelete(upload) }
        )
        binding.rvHistory.adapter = adapter
    }

    private fun setupObservers() {
        viewModel.uploadHistory.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
            binding.emptyState.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
            binding.rvHistory.visibility  = if (list.isEmpty()) View.GONE   else View.VISIBLE
        }

        viewModel.syncState.observe(viewLifecycleOwner) { state ->
            binding.swipeRefresh.isRefreshing = state is SyncState.Loading
            if (state is SyncState.Error) {
                binding.tvSyncError.visibility = View.VISIBLE
                binding.tvSyncError.text = "Sync error: ${state.message}"
            } else {
                binding.tvSyncError.visibility = View.GONE
            }
        }

        viewModel.deleteState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is DeleteState.Success -> viewModel.clearDeleteState()
                is DeleteState.Error   -> {
                    MaterialAlertDialogBuilder(requireContext())
                        .setTitle("Delete failed")
                        .setMessage(state.message)
                        .setPositiveButton("OK", null)
                        .show()
                    viewModel.clearDeleteState()
                }
                else -> {}
            }
        }
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener { viewModel.syncHistory() }
    }

    private fun confirmDelete(upload: UploadSummary) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Delete Upload")
            .setMessage("Delete \"${upload.filename}\"? This cannot be undone.")
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Delete") { _, _ -> viewModel.deleteUpload(upload.id) }
            .show()
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
