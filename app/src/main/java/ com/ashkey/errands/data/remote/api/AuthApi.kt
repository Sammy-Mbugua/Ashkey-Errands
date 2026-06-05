package com.ashkey.errands.data.remote.api

// ============================================================
// FILE: data/remote/api/AuthApi.kt
// PURPOSE: Retrofit interface for /api/v1/auth/* endpoints.
// ============================================================

import com.ashkey.errands.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface AuthApi {

    @POST("api/v1/auth/register")
    suspend fun register(@Body body: UserCreateRequest): Response<UserResponse>

    @POST("api/v1/auth/login")
    suspend fun login(@Body body: UserLoginRequest): Response<TokenResponse>

    @POST("api/v1/auth/refresh")
    suspend fun refresh(@Body body: RefreshRequest): Response<TokenResponse>

    @GET("api/v1/auth/me")
    suspend fun me(): Response<UserResponse>

    @POST("api/v1/auth/logout")
    suspend fun logout(): Response<Unit>
}
