package com.ashkey.errands.data.remote.api

// ============================================================
// FILE: data/remote/api/ApiServiceLocator.kt
// PURPOSE: Simple service locator (no Hilt/Dagger required).
//          Access API services via ApiServiceLocator.auth, .customer, etc.
// ============================================================

import com.ashkey.errands.network.RetrofitClient

object ApiServiceLocator {
    val auth:     AuthApi     by lazy { RetrofitClient.instance.create(AuthApi::class.java) }
    val customer: CustomerApi by lazy { RetrofitClient.instance.create(CustomerApi::class.java) }
    val rider:    RiderApi    by lazy { RetrofitClient.instance.create(RiderApi::class.java) }
    val admin:    AdminApi    by lazy { RetrofitClient.instance.create(AdminApi::class.java) }
}
