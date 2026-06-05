package com.ashkey.errands.ui.auth

// ============================================================
// FILE: ui/auth/AuthViewModel.kt
// PURPOSE: Drives login and registration screens.
//          Exposes authState LiveData that fragments observe.
// ============================================================

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashkey.errands.data.remote.ApiResult
import com.ashkey.errands.data.remote.dto.UserResponse
import com.ashkey.errands.data.repository.AuthRepository
import kotlinx.coroutines.launch

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val user: UserResponse? = null) : AuthState()
    data class Error(val message: String) : AuthState()
}

class AuthViewModel : ViewModel() {

    private val _authState = MutableLiveData<AuthState>(AuthState.Idle)
    val authState: LiveData<AuthState> = _authState

    fun login(email: String, password: String) {
        _authState.value = AuthState.Loading
        viewModelScope.launch {
            when (val result = AuthRepository.login(email, password)) {
                is ApiResult.Success -> {
                    // fetch full user profile after login
                    when (val me = AuthRepository.me()) {
                        is ApiResult.Success -> _authState.value = AuthState.Success(me.data)
                        else -> _authState.value = AuthState.Success()
                    }
                }
                is ApiResult.Error -> _authState.value = AuthState.Error(result.message)
                else -> {}
            }
        }
    }

    fun register(
        email: String, phone: String, password: String,
        firstName: String, lastName: String, role: String = "customer"
    ) {
        _authState.value = AuthState.Loading
        viewModelScope.launch {
            when (val result = AuthRepository.register(email, phone, password, firstName, lastName, role)) {
                is ApiResult.Success -> _authState.value = AuthState.Success(result.data)
                is ApiResult.Error   -> _authState.value = AuthState.Error(result.message)
                else -> {}
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            AuthRepository.logout()
            _authState.value = AuthState.Idle
        }
    }
}
