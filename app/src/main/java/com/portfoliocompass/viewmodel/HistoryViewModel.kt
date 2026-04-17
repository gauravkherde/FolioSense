package com.portfoliocompass.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.*
import com.portfoliocompass.model.*
import com.portfoliocompass.repository.PortfolioRepository
import com.portfoliocompass.utils.*
import com.portfoliocompass.utils.Mappers.buildPortfolio
import com.portfoliocompass.utils.Mappers.toDomain
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import javax.inject.Inject

// ─── History ViewModel ────────────────────────────────────────────────────────

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val portfolioRepo: PortfolioRepository
) : ViewModel() {

    /** Backed by Room Flow — auto-updates on inserts/deletes. */
    val uploadHistory: LiveData<List<UploadSummary>> =
        portfolioRepo.uploadHistoryFlow.asLiveData()

    private val _syncState = MutableLiveData<SyncState>(SyncState.Idle)
    val syncState: LiveData<SyncState> = _syncState

    private val _deleteState = MutableLiveData<DeleteState>(DeleteState.Idle)
    val deleteState: LiveData<DeleteState> = _deleteState

    fun syncHistory() {
        viewModelScope.launch {
            _syncState.value = SyncState.Loading
            when (val res = portfolioRepo.syncUploadHistory()) {
                is Result.Success -> _syncState.value = SyncState.Success
                is Result.Error   -> _syncState.value = SyncState.Error(res.message)
                else -> {}
            }
        }
    }

    fun deleteUpload(uploadId: String) {
        viewModelScope.launch {
            _deleteState.value = DeleteState.Loading
            when (val res = portfolioRepo.deleteUpload(uploadId)) {
                is Result.Success -> _deleteState.value = DeleteState.Success
                is Result.Error   -> _deleteState.value = DeleteState.Error(res.message)
                else -> {}
            }
        }
    }

    fun clearDeleteState() { _deleteState.value = DeleteState.Idle }
    fun clearSyncState()   { _syncState.value   = SyncState.Idle }
}

sealed class SyncState {
    object Idle    : SyncState()
    object Loading : SyncState()
    object Success : SyncState()
    data class Error(val message: String) : SyncState()
}

sealed class DeleteState {
    object Idle    : DeleteState()
    object Loading : DeleteState()
    object Success : DeleteState()
    data class Error(val message: String) : DeleteState()
}

// ─── Upload / Parse ViewModel ─────────────────────────────────────────────────

@HiltViewModel
class UploadViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val portfolioRepo: PortfolioRepository
) : ViewModel() {

    private val _parseState = MutableLiveData<ParseUploadState>(ParseUploadState.Idle)
    val parseState: LiveData<ParseUploadState> = _parseState

    private val _saveState = MutableLiveData<SaveUploadState>(SaveUploadState.Idle)
    val saveState: LiveData<SaveUploadState> = _saveState

    /** Holds parsed-but-not-yet-saved portfolio for preview. */
    private var pendingPortfolio: Portfolio? = null
    private var pendingFilename: String = ""

    fun parseExcel(uri: Uri, filename: String) {
        viewModelScope.launch {
            _parseState.value = ParseUploadState.Loading
            try {
                val result = parsePortfolioExcel(context, uri)
                if (result.stocks.isEmpty() && result.mutualFunds.isEmpty()) {
                    _parseState.value = ParseUploadState.Error("No portfolio data found in the file. Please check the format.")
                    return@launch
                }
                val stocks = result.stocks.map { it.toDomain() }
                val mfs    = result.mutualFunds.map { it.toDomain() }
                val portfolio = buildPortfolio(stocks, mfs)
                pendingPortfolio = portfolio
                pendingFilename  = filename
                _parseState.value = ParseUploadState.Parsed(portfolio, result.broker.name)
            } catch (e: Exception) {
                _parseState.value = ParseUploadState.Error("Failed to parse file: ${e.message}")
            }
        }
    }

    fun savePendingPortfolio() {
        val portfolio = pendingPortfolio ?: return
        viewModelScope.launch {
            _saveState.value = SaveUploadState.Loading
            when (val res = portfolioRepo.savePortfolio(portfolio, pendingFilename)) {
                is Result.Success -> _saveState.value = SaveUploadState.Success(res.data)
                is Result.Error   -> _saveState.value = SaveUploadState.Error(res.message)
                else -> {}
            }
        }
    }

    fun clearParseState() { _parseState.value = ParseUploadState.Idle }
    fun clearSaveState()  { _saveState.value  = SaveUploadState.Idle }
}

sealed class ParseUploadState {
    object Idle    : ParseUploadState()
    object Loading : ParseUploadState()
    data class Parsed(val portfolio: Portfolio, val broker: String) : ParseUploadState()
    data class Error(val message: String) : ParseUploadState()
}

sealed class SaveUploadState {
    object Idle    : SaveUploadState()
    object Loading : SaveUploadState()
    data class Success(val uploadId: String) : SaveUploadState()
    data class Error(val message: String)   : SaveUploadState()
}
