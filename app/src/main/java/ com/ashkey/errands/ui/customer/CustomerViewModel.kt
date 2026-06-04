package com.ashkey.errands.ui.customer


import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.ashkey.errands.data.model.Order
import com.ashkey.errands.data.model.ServiceType
import com.ashkey.errands.data.repository.OrderRepository

class CustomerViewModel : ViewModel() {

    // --- Selected service type (set when a service grid button is tapped) ---
    // MutableLiveData is writable internally; external code reads LiveData only
    private val _selectedService = MutableLiveData<ServiceType>(ServiceType.GROCERY)
    val selectedService: LiveData<ServiceType> = _selectedService

    // --- Recent orders for Home screen ---
    private val _recentOrders = MutableLiveData<List<Order>>()
    val recentOrders: LiveData<List<Order>> = _recentOrders

    // --- Payment method selection ("mpesa" | "card" | "cash") ---
    private val _paymentMethod = MutableLiveData<String>("mpesa")
    val paymentMethod: LiveData<String> = _paymentMethod

    // --- Pickup and dropoff addresses from OrderFragment ---
    private val _pickup  = MutableLiveData<String>("")
    private val _dropoff = MutableLiveData<String>("")
    val pickup: LiveData<String>  = _pickup
    val dropoff: LiveData<String> = _dropoff

    init {
        loadRecentOrders()
    }

    /** Called when user taps a service icon in the grid */
    fun selectService(type: ServiceType) {
        _selectedService.value = type
    }

    /** Called when user changes the payment method */
    fun selectPaymentMethod(method: String) {
        _paymentMethod.value = method
    }

    fun setPickup(address: String)  { _pickup.value  = address }
    fun setDropoff(address: String) { _dropoff.value = address }

    private fun loadRecentOrders() {
        // In production this would be a coroutine calling a Retrofit endpoint
        _recentOrders.value = OrderRepository.getCustomerOrders()
    }
}
