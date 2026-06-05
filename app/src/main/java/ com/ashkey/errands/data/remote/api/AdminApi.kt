package com.ashkey.errands.data.remote.api

// ============================================================
// FILE: data/remote/api/AdminApi.kt
// PURPOSE: Retrofit interface for /api/v1/admin/* endpoints.
// ============================================================

import com.ashkey.errands.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface AdminApi {

    @GET("api/v1/admin/pricing")
    suspend fun listPricing(): Response<List<PricingConfigDto>>

    @POST("api/v1/admin/pricing")
    suspend fun upsertPricing(@Body body: PricingConfigDto): Response<PricingConfigDto>

    @POST("api/v1/admin/assign-rider")
    suspend fun assignRider(@Body body: AdminAssignRiderRequest): Response<AssignmentDto>

    @GET("api/v1/admin/escalated-requests")
    suspend fun listEscalated(): Response<List<RequestDto>>

    @GET("api/v1/admin/users")
    suspend fun listUsers(@Query("role") role: String? = null): Response<List<UserResponse>>

    @POST("api/v1/admin/users/{user_id}/deactivate")
    suspend fun deactivateUser(@Path("user_id") userId: String): Response<Unit>

    @GET("api/v1/admin/stats")
    suspend fun getDashboardStats(): Response<Map<String, Any>>
}
