package com.ashkey.errands.data.remote.api

// ============================================================
// FILE: data/remote/api/RiderApi.kt
// PURPOSE: Retrofit interface for /api/v1/rider/* endpoints.
// ============================================================

import com.ashkey.errands.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface RiderApi {

    @GET("api/v1/rider/profile")
    suspend fun getProfile(): Response<ProfileDto>

    @PATCH("api/v1/rider/profile")
    suspend fun updateProfile(@Body body: UpdateProfileRequest): Response<ProfileDto>

    @POST("api/v1/rider/availability")
    suspend fun setAvailability(@Body body: RiderAvailabilityRequest): Response<Unit>

    @POST("api/v1/rider/location")
    suspend fun updateLocation(@Body body: LocationUpdateRequest): Response<Unit>

    @GET("api/v1/rider/assignments/pending")
    suspend fun listPendingAssignments(): Response<List<AssignmentDto>>

    @POST("api/v1/rider/assignments/{assignment_id}/respond")
    suspend fun respondToAssignment(
        @Path("assignment_id") assignmentId: String,
        @Body body: AssignmentResponseRequest
    ): Response<AssignmentDto>

    @GET("api/v1/rider/trips/active")
    suspend fun getActiveTrips(): Response<List<RequestDto>>

    @POST("api/v1/rider/trips/{request_id}/start")
    suspend fun startTrip(@Path("request_id") requestId: String): Response<RequestDto>

    @POST("api/v1/rider/trips/{request_id}/complete")
    suspend fun completeTrip(@Path("request_id") requestId: String): Response<RequestDto>

    @POST("api/v1/rider/ratings")
    suspend fun submitRating(@Body body: CreateRatingRequest): Response<RatingDto>

    @GET("api/v1/rider/notifications")
    suspend fun listNotifications(
        @Query("unread_only") unreadOnly: Boolean = false
    ): Response<List<NotificationDto>>
}
