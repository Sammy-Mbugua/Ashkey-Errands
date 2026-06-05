package com.ashkey.errands.ui.customer

// ============================================================
// FILE: ui/customer/CustomerViewModel.kt  (UPDATED)
// PURPOSE: Now fetches real data from CustomerRepository
//          instead of the mock OrderRepository.
// ============================================================

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashkey.errands.data.remote.ApiResult
import com.ashkey.errands.data.remote.dto.*
import com.ashkey.errands.data.repository.CustomerRepository
import com.ashkey.errands.data.model.ServiceType
import kotlinx.coroutines.launch

class CustomerViewModel : ViewModel() {

    // ── Selected service ─────────────────────────────────────
    private val _selectedService = MutableLiveData<ServiceType>(ServiceType.GROCERY)
    val selectedService: LiveData<ServiceType> = _selectedService

    // ── Orders list (maps from RequestDto) ───────────────────
    private val _requests = MutableLiveData<List<RequestDto>>()
    val requests: LiveData<List<RequestDto>> = _requests

    // ── Kept for backward compat with OrderAdapter ────────────
    // (maps RequestDto → local Order model)
    private val _recentOrders = MutableLiveData<List<com.ashkey.errands.data.model.Order>>()
    val recentOrders: LiveData<List<com.ashkey.errands.data.model.Order>> = _recentOrders

    // ── Active request after creation ────────────────────────
    private val _activeRequest = MutableLiveData<RequestDto?>()
    val activeRequest: LiveData<RequestDto?> = _activeRequest

    // ── Fare estimate ─────────────────────────────────────────
    private val _fareEstimate = MutableLiveData<FareEstimateDto?>()
    val fareEstimate: LiveData<FareEstimateDto?> = _fareEstimate

    // ── Billing for payment screen ────────────────────────────
    private val _billing = MutableLiveData<BillingDto?>()
    val billing: LiveData<BillingDto?> = _billing

    // ── Payment result ────────────────────────────────────────
    private val _transaction = MutableLiveData<TransactionDto?>()
    val transaction: LiveData<TransactionDto?> = _transaction

    // ── Error / loading ───────────────────────────────────────
    private val _error   = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _loading = MutableLiveData<Boolean>(false)
    val loading: LiveData<Boolean> = _loading

    // ── Pickup / dropoff ──────────────────────────────────────
    private val _pickup  = MutableLiveData<String>("")
    private val _dropoff = MutableLiveData<String>("")
    val pickup:  LiveData<String> = _pickup
    val dropoff: LiveData<String> = _dropoff

    // ── Payment method ────────────────────────────────────────
    private val _paymentMethod = MutableLiveData<String>("mpesa")
    val paymentMethod: LiveData<String> = _paymentMethod

    // ── Phone for M-Pesa ─────────────────────────────────────
    var mpesaPhone: String = ""

    init { loadRequests() }

    // ─────────────────────────────────────────────────────────

    fun selectService(type: ServiceType) { _selectedService.value = type }
    fun selectPaymentMethod(method: String) { _paymentMethod.value = method }
    fun setPickup(address: String)  { _pickup.value  = address }
    fun setDropoff(address: String) { _dropoff.value = address }

    // ── Load order history ────────────────────────────────────
    fun loadRequests() {
        viewModelScope.launch {
            _loading.value = true
            when (val result = CustomerRepository.listRequests()) {
                is ApiResult.Success -> {
                    _requests.value = result.data
                    _recentOrders.value = result.data.map { it.toLocalOrder() }
                }
                is ApiResult.Error -> _error.value = result.message
                else -> {}
            }
            _loading.value = false
        }
    }

    // ── Fare estimate ─────────────────────────────────────────
    fun fetchFareEstimate(
        pickupLat: Double, pickupLon: Double,
        dropoffLat: Double, dropoffLon: Double,
        type: String = "ride"
    ) {
        viewModelScope.launch {
            when (val result = CustomerRepository.getFareEstimate(pickupLat, pickupLon, dropoffLat, dropoffLon, type)) {
                is ApiResult.Success -> _fareEstimate.value = result.data
                is ApiResult.Error   -> _error.value = result.message
                else -> {}
            }
        }
    }

    // ── Create order ──────────────────────────────────────────
    fun createRequest(
        type: String,
        pickupLat: Double, pickupLon: Double, pickupAddress: String,
        dropoffLat: Double, dropoffLon: Double, dropoffAddress: String,
        notes: String? = null
    ) {
        viewModelScope.launch {
            _loading.value = true
            val req = CreateRideRequest(
                requestType      = type,
                pickupLatitude   = pickupLat,
                pickupLongitude  = pickupLon,
                pickupAddress    = pickupAddress,
                dropoffLatitude  = dropoffLat,
                dropoffLongitude = dropoffLon,
                dropoffAddress   = dropoffAddress,
                packageDescription = notes
            )
            when (val result = CustomerRepository.createRequest(req)) {
                is ApiResult.Success -> {
                    _activeRequest.value = result.data
                    loadRequests()
                }
                is ApiResult.Error -> _error.value = result.message
                else -> {}
            }
            _loading.value = false
        }
    }

    // ── Load billing for current active request ───────────────
    fun loadBilling(requestId: String) {
        viewModelScope.launch {
            when (val result = CustomerRepository.getBilling(requestId)) {
                is ApiResult.Success -> _billing.value = result.data
                is ApiResult.Error   -> _error.value = result.message
                else -> {}
            }
        }
    }

    // ── Initiate M-Pesa payment ───────────────────────────────
    fun initiatePayment(billingId: String, phone: String, method: String = "mpesa") {
        viewModelScope.launch {
            _loading.value = true
            when (val result = CustomerRepository.initiatePayment(billingId, phone, method)) {
                is ApiResult.Success -> _transaction.value = result.data
                is ApiResult.Error   -> _error.value = result.message
                else -> {}
            }
            _loading.value = false
        }
    }

    // ── Cancel a request ─────────────────────────────────────
    fun cancelRequest(requestId: String) {
        viewModelScope.launch {
            when (val result = CustomerRepository.cancelRequest(requestId)) {
                is ApiResult.Success -> loadRequests()
                is ApiResult.Error   -> _error.value = result.message
                else -> {}
            }
        }
    }

    fun clearError() { _error.value = null }
}

// ── Mapper: API RequestDto → local Order model ────────────────
private fun RequestDto.toLocalOrder(): com.ashkey.errands.data.model.Order {
    val svcType = when (requestType) {
        "delivery" -> com.ashkey.errands.data.model.ServiceType.PARCEL
        else        -> com.ashkey.errands.data.model.ServiceType.OTHER
    }
    val status = when (requestStatus) {
        "completed"       -> com.ashkey.errands.data.model.OrderStatus.DELIVERED
        "in_progress"     -> com.ashkey.errands.data.model.OrderStatus.IN_TRANSIT
        "cancelled"       -> com.ashkey.errands.data.model.OrderStatus.CANCELLED
        else              -> com.ashkey.errands.data.model.OrderStatus.PENDING
    }
    return com.ashkey.errands.data.model.Order(
        id               = id.take(8).uppercase(),
        customerName     = "Me",
        customerInitials = "ME",
        serviceType      = svcType,
        riderName        = null,
        status           = status,
        pickupLocation   = pickupAddress,
        dropoffLocation  = dropoffAddress,
        distanceKm       = distanceKm ?: 0.0,
        pricingKsh       = estimatedFare?.replace(Regex("[^0-9]"), "")?.toIntOrNull() ?: 0
    )
}
