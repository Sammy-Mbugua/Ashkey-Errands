package com.ashkey.errands.ui.driver

// ============================================================
// FILE: ui/driver/DriverViewModel.kt  (UPDATED)
// PURPOSE: Polls real pending assignments from the API,
//          handles accept/decline, start/complete trip,
//          and periodic location updates.
// ============================================================

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashkey.errands.data.remote.ApiResult
import com.ashkey.errands.data.remote.dto.AssignmentDto
import com.ashkey.errands.data.remote.dto.RequestDto
import com.ashkey.errands.data.model.Earning
import com.ashkey.errands.data.repository.OrderRepository
import com.ashkey.errands.data.repository.RiderRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class DriverViewModel : ViewModel() {

    // ── Online status ─────────────────────────────────────────
    private val _isOnline = MutableLiveData<Boolean>(false)
    val isOnline: LiveData<Boolean> = _isOnline

    // ── Pending assignments from API ──────────────────────────
    private val _pendingAssignments = MutableLiveData<List<AssignmentDto>>()
    val pendingAssignments: LiveData<List<AssignmentDto>> = _pendingAssignments

    // ── Active trips ──────────────────────────────────────────
    private val _activeTrips = MutableLiveData<List<RequestDto>>()
    val activeTrips: LiveData<List<RequestDto>> = _activeTrips

    // ── Earnings (still from mock until backend has history endpoint) ──
    private val _earnings = MutableLiveData<List<Earning>>()
    val earnings: LiveData<List<Earning>> = _earnings

    // ── Error ─────────────────────────────────────────────────
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    // ── Last known location ───────────────────────────────────
    var lastLat: Double = -1.286389   // Nairobi default
    var lastLon: Double = 36.817223

    init {
        _earnings.value = OrderRepository.getDriverEarnings()
        startPollingAssignments()
    }

    // ── Go online / offline ───────────────────────────────────
    fun setOnlineStatus(online: Boolean) {
        _isOnline.value = online
        viewModelScope.launch {
            RiderRepository.setAvailability(online, lastLat, lastLon)
        }
    }

    // ── Poll pending assignments every 10 s when online ───────
    private fun startPollingAssignments() {
        viewModelScope.launch {
            while (isActive) {
                if (_isOnline.value == true) {
                    fetchPendingAssignments()
                    fetchActiveTrips()
                }
                delay(10_000)
            }
        }
    }

    fun fetchPendingAssignments() {
        viewModelScope.launch {
            when (val result = RiderRepository.getPendingAssignments()) {
                is ApiResult.Success -> _pendingAssignments.value = result.data
                is ApiResult.Error   -> _error.value = result.message
                else -> {}
            }
        }
    }

    fun fetchActiveTrips() {
        viewModelScope.launch {
            when (val result = RiderRepository.getActiveTrips()) {
                is ApiResult.Success -> _activeTrips.value = result.data
                is ApiResult.Error   -> { /* silent */ }
                else -> {}
            }
        }
    }

    fun acceptAssignment(assignmentId: String) {
        viewModelScope.launch {
            when (val result = RiderRepository.respondToAssignment(assignmentId, accept = true)) {
                is ApiResult.Success -> fetchPendingAssignments()
                is ApiResult.Error   -> _error.value = result.message
                else -> {}
            }
        }
    }

    fun declineAssignment(assignmentId: String) {
        viewModelScope.launch {
            when (val result = RiderRepository.respondToAssignment(assignmentId, accept = false)) {
                is ApiResult.Success -> fetchPendingAssignments()
                is ApiResult.Error   -> _error.value = result.message
                else -> {}
            }
        }
    }

    fun startTrip(requestId: String) {
        viewModelScope.launch {
            when (val result = RiderRepository.startTrip(requestId)) {
                is ApiResult.Success -> fetchActiveTrips()
                is ApiResult.Error   -> _error.value = result.message
                else -> {}
            }
        }
    }

    fun completeTrip(requestId: String) {
        viewModelScope.launch {
            when (val result = RiderRepository.completeTrip(requestId)) {
                is ApiResult.Success -> fetchActiveTrips()
                is ApiResult.Error   -> _error.value = result.message
                else -> {}
            }
        }
    }

    fun updateLocation(lat: Double, lon: Double) {
        lastLat = lat; lastLon = lon
        viewModelScope.launch { RiderRepository.updateLocation(lat, lon) }
    }

    fun clearError() { _error.value = null }
}
