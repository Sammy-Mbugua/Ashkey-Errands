package com.ashkey.errands.network


// ============================================================
// FILE: network/RetrofitClient.kt
// PURPOSE: Single Retrofit instance + OkHttp with auth interceptor.
//          Reads stored JWT from TokenManager and injects it as
//          "Authorization: Bearer <token>" on every request.
// ============================================================

import com.ashkey.errands.network.TokenManager
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {

    // ── Change this to your actual server URL ──────────────────
    const val BASE_URL = "http://10.0.2.2:8000/"   // Android emulator → localhost
    // For a real device on the same Wi-Fi: "http://192.168.x.x:8000/"
    // ──────────────────────────────────────────────────────────

    private val authInterceptor = Interceptor { chain ->
        val token = TokenManager.accessToken
        val request = if (token != null) {
            chain.request().newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            chain.request()
        }
        chain.proceed(request)
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    val instance: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}
