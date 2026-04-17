package com.portfoliocompass.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.portfoliocompass.repository.AuthRepository
import com.portfoliocompass.utils.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepo: AuthRepository
) : ViewModel() {

    private val _authState = MutableLiveData<AuthState>()
    val authState: LiveData<AuthState> = _authState

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            when (val res = authRepo.signIn(email, password)) {
                is Result.Success -> _authState.value = AuthState.SignedIn
                is Result.Error   -> _authState.value = AuthState.Error(res.message)
                else -> {}
            }
            _isLoading.value = false
        }
    }

    fun signUp(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            when (val res = authRepo.signUp(email, password)) {
                is Result.Success -> _authState.value = AuthState.SignedUp
                is Result.Error   -> _authState.value = AuthState.Error(res.message)
                else -> {}
            }
            _isLoading.value = false
        }
    }

    fun resetPassword(email: String) {
        viewModelScope.launch {
            _isLoading.value = true
            when (val res = authRepo.resetPassword(email)) {
                is Result.Success -> _authState.value = AuthState.PasswordResetSent
                is Result.Error   -> _authState.value = AuthState.Error(res.message)
                else -> {}
            }
            _isLoading.value = false
        }
    }

    fun signOut() {
        viewModelScope.launch {
            authRepo.signOut()
            _authState.value = AuthState.SignedOut
        }
    }

    fun clearState() {
        _authState.value = AuthState.Idle
    }
}

sealed class AuthState {
    object Idle            : AuthState()
    object SignedIn        : AuthState()
    object SignedUp        : AuthState()
    object SignedOut       : AuthState()
    object PasswordResetSent : AuthState()
    data class Error(val message: String) : AuthState()
}
