package com.ashkey.errands.ui.driver



import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.ashkey.errands.data.model.Earning
import com.ashkey.errands.data.model.Order
import com.ashkey.errands.data.repository.OrderRepository

class DriverViewModel : ViewModel() {

    // Driver online/offline state
    private val _isOnline = MutableLiveData<Boolean>(true)
    val isOnline: LiveData<Boolean> = _isOnline

    // Available orders (only shown when online)
    private val _availableOrders = MutableLiveData<List<Order>>()
    val availableOrders: LiveData<List<Order>> = _availableOrders

    // Weekly earnings data for bar chart
    private val _earnings = MutableLiveData<List<Earning>>()
    val earnings: LiveData<List<Earning>> = _earnings

    init {
        loadAvailableOrders()
        loadEarnings()
    }

    fun setOnlineStatus(online: Boolean) {
        _isOnline.value = online
        if (online) loadAvailableOrders() else _availableOrders.value = emptyList()
    }

    private fun loadAvailableOrders() {
        _availableOrders.value = OrderRepository.getAvailableOrders()
    }

    private fun loadEarnings() {
        _earnings.value = OrderRepository.getDriverEarnings()
    }
}
