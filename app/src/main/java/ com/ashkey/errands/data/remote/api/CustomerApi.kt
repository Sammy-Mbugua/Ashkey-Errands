package com.ashkey.errands.data.remote.api

// ============================================================
// FILE: data/remote/api/CustomerApi.kt
// PURPOSE: Retrofit interface for /api/v1/customer/* endpoints.
// ============================================================

import com.ashkey.errands.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface CustomerApi {

    // ── Profile ──────────────────────────────────────────────

    @GET("api/v1/customer/profile")
    suspend fun getProfile(): Response<ProfileDto>

    @PATCH("api/v1/customer/profile")
    suspend fun updateProfile(@Body body: UpdateProfileRequest): Response<ProfileDto>

    // ── Fare Estimate ────────────────────────────────────────

    @GET("api/v1/customer/fare-estimate")
    suspend fun getFareEstimate(
        @Query("pickup_lat")   pickupLat: Double,
        @Query("pickup_lon")   pickupLon: Double,
        @Query("dropoff_lat")  dropoffLat: Double,
        @Query("dropoff_lon")  dropoffLon: Double,
        @Query("request_type") requestType: String = "ride"
    ): Response<FareEstimateDto>

    // ── Requests ─────────────────────────────────────────────

    @GET("api/v1/customer/requests")
    suspend fun listRequests(): Response<List<RequestDto>>

    @POST("api/v1/customer/requests")
    suspend fun createRequest(@Body body: CreateRideRequest): Response<RequestDto>

    @GET("api/v1/customer/requests/{request_id}")
    suspend fun getRequest(@Path("request_id") requestId: String): Response<RequestDto>

    @POST("api/v1/customer/requests/{request_id}/cancel")
    suspend fun cancelRequest(
        @Path("request_id") requestId: String,
        @Query("reason") reason: String = "Customer cancelled"
    ): Response<RequestDto>

    // ── Billing ──────────────────────────────────────────────

    @GET("api/v1/customer/billing/{request_id}")
    suspend fun getBilling(@Path("request_id") requestId: String): Response<BillingDto>

    // ── Payments ─────────────────────────────────────────────

    @POST("api/v1/customer/payments/initiate")
    suspend fun initiatePayment(@Body body: InitiatePaymentRequest): Response<TransactionDto>

    // ── Ratings ──────────────────────────────────────────────

    @POST("api/v1/customer/ratings")
    suspend fun submitRating(@Body body: CreateRatingRequest): Response<RatingDto>

    // ── Favourites ───────────────────────────────────────────

    @POST("api/v1/customer/favourites/{rider_id}")
    suspend fun addFavourite(@Path("rider_id") riderId: String): Response<Unit>

    @DELETE("api/v1/customer/favourites/{rider_id}")
    suspend fun removeFavourite(@Path("rider_id") riderId: String): Response<Unit>

    // ── Notifications ────────────────────────────────────────

    @GET("api/v1/customer/notifications")
    suspend fun listNotifications(
        @Query("unread_only") unreadOnly: Boolean = false
    ): Response<List<NotificationDto>>

    @POST("api/v1/customer/notifications/{notification_id}/read")
    suspend fun markNotificationRead(
        @Path("notification_id") notificationId: String
    ): Response<Unit>
}
