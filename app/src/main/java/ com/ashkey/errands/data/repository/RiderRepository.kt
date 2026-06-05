package com.ashkey.errands.data.repository

// ============================================================
// FILE: data/repository/RiderRepository.kt
// ============================================================

import com.ashkey.errands.data.remote.ApiResult
import com.ashkey.errands.data.remote.api.ApiServiceLocator
import com.ashkey.errands.data.remote.dto.*
import com.ashkey.errands.data.remote.safeApiCall

object RiderRepository {

    suspend fun getProfile(): ApiResult<ProfileDto> = safeApiCall {
        ApiServiceLocator.rider.getProfile()
    }

    suspend fun setAvailability(isAvailable: Boolean, lat: Double, lon: Double): ApiResult<Unit> = safeApiCall {
        ApiServiceLocator.rider.setAvailability(RiderAvailabilityRequest(isAvailable, lat, lon))
    }

    suspend fun updateLocation(lat: Double, lon: Double, heading: Double? = null): ApiResult<Unit> = safeApiCall {
        ApiServiceLocator.rider.updateLocation(LocationUpdateRequest(lat, lon, heading))
    }

    suspend fun getPendingAssignments(): ApiResult<List<AssignmentDto>> = safeApiCall {
        ApiServiceLocator.rider.listPendingAssignments()
    }

    suspend fun respondToAssignment(
        assignmentId: String,
        accept: Boolean,
        rejectionReason: String? = null
    ): ApiResult<AssignmentDto> = safeApiCall {
        ApiServiceLocator.rider.respondToAssignment(
            assignmentId, AssignmentResponseRequest(accept, rejectionReason)
        )
    }

    suspend fun getActiveTrips(): ApiResult<List<RequestDto>> = safeApiCall {
        ApiServiceLocator.rider.getActiveTrips()
    }

    suspend fun startTrip(requestId: String): ApiResult<RequestDto> = safeApiCall {
        ApiServiceLocator.rider.startTrip(requestId)
    }

    suspend fun completeTrip(requestId: String): ApiResult<RequestDto> = safeApiCall {
        ApiServiceLocator.rider.completeTrip(requestId)
    }

    suspend fun submitRating(requestId: String, rateeId: String, score: Int, comment: String? = null): ApiResult<RatingDto> = safeApiCall {
        ApiServiceLocator.rider.submitRating(CreateRatingRequest(requestId, rateeId, score, comment))
    }

    suspend fun getNotifications(unreadOnly: Boolean = false): ApiResult<List<NotificationDto>> = safeApiCall {
        ApiServiceLocator.rider.listNotifications(unreadOnly)
    }
}
