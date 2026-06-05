package com.ashkey.errands.ui.admin

// ============================================================
// FILE: ui/admin/AdminViewModel.kt  (UPDATED)
// ============================================================

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashkey.errands.data.remote.ApiResult
import com.ashkey.errands.data.remote.dto.RequestDto
import com.ashkey.errands.data.remote.dto.UserResponse
import com.ashkey.errands.data.repository.AdminRepository
import com.ashkey.errands.data.repository.OrderRepository  // still used for rider list (mock)
import com.ashkey.errands.data.model.Rider
import kotlinx.coroutines.launch

class AdminViewModel : ViewModel() {

    // Live orders from API
    private val _apiOrders = MutableLiveData<List<RequestDto>>()
    val apiOrders: LiveData<List<RequestDto>> = _apiOrders

    // Riders from mock (no rider list endpoint yet; use /admin/users?role=rider)
    private val _riders = MutableLiveData<List<Rider>>()
    val riders: LiveData<List<Rider>> = _riders

    // Stats map from API
    private val _stats = MutableLiveData<Map<String, Any>>()
    val stats: LiveData<Map<String, Any>> = _stats

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            // Stats
            when (val result = AdminRepository.getStats()) {
                is ApiResult.Success -> _stats.value = result.data
                is ApiResult.Error   -> _error.value = result.message
                else -> {}
            }
            // All orders (escalated list for now)
            when (val result = AdminRepository.getAllOrders()) {
                is ApiResult.Success -> _apiOrders.value = result.data
                is ApiResult.Error   -> { /* silently fall back */ }
                else -> {}
            }
            // Riders — mock until rider list endpoint is stable
            _riders.value = OrderRepository.getRiders()
        }
    }

    fun assignRider(requestId: String, riderId: String) {
        viewModelScope.launch {
            when (val result = AdminRepository.assignRider(requestId, riderId)) {
                is ApiResult.Success -> refresh()
                is ApiResult.Error   -> _error.value = result.message
                else -> {}
            }
        }
    }

    fun clearError() { _error.value = null }
}
