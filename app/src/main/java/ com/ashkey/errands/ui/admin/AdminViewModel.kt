package com.ashkey.errands.ui.admin


import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.ashkey.errands.data.model.Order
import com.ashkey.errands.data.model.Rider
import com.ashkey.errands.data.repository.OrderRepository

class AdminViewModel : ViewModel() {

    private val _orders = MutableLiveData<List<Order>>()
    val orders: LiveData<List<Order>> = _orders

    private val _riders = MutableLiveData<List<Rider>>()
    val riders: LiveData<List<Rider>> = _riders

    private val _stats = MutableLiveData<Map<String, String>>()
    val stats: LiveData<Map<String, String>> = _stats

    init {
        _orders.value = OrderRepository.getAllOrders()
        _riders.value = OrderRepository.getRiders()
        _stats.value  = OrderRepository.getAdminStats()
    }

    /** Refresh all data — called from swipe-to-refresh in production */
    fun refresh() {
        _orders.value = OrderRepository.getAllOrders()
        _riders.value = OrderRepository.getRiders()
        _stats.value  = OrderRepository.getAdminStats()
    }
}


