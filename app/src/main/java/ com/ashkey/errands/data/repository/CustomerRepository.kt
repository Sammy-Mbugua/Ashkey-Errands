package com.ashkey.errands.data.repository

// ============================================================
// FILE: data/repository/CustomerRepository.kt
// PURPOSE: Customer-facing operations: profile, orders,
//          fare estimates, billing, payments, ratings.
// ============================================================

import com.ashkey.errands.data.remote.ApiResult
import com.ashkey.errands.data.remote.api.ApiServiceLocator
import com.ashkey.errands.data.remote.dto.*
import com.ashkey.errands.data.remote.safeApiCall

object CustomerRepository {

    // ── Profile ──────────────────────────────────────────────

    suspend fun getProfile(): ApiResult<ProfileDto> = safeApiCall {
        ApiServiceLocator.customer.getProfile()
    }

    suspend fun updateProfile(req: UpdateProfileRequest): ApiResult<ProfileDto> = safeApiCall {
        ApiServiceLocator.customer.updateProfile(req)
    }

    // ── Fare Estimate ────────────────────────────────────────

    suspend fun getFareEstimate(
        pickupLat: Double, pickupLon: Double,
        dropoffLat: Double, dropoffLon: Double,
        type: String = "ride"
    ): ApiResult<FareEstimateDto> = safeApiCall {
        ApiServiceLocator.customer.getFareEstimate(pickupLat, pickupLon, dropoffLat, dropoffLon, type)
    }

    // ── Requests ─────────────────────────────────────────────

    suspend fun listRequests(): ApiResult<List<RequestDto>> = safeApiCall {
        ApiServiceLocator.customer.listRequests()
    }

    suspend fun createRequest(req: CreateRideRequest): ApiResult<RequestDto> = safeApiCall {
        ApiServiceLocator.customer.createRequest(req)
    }

    suspend fun getRequest(requestId: String): ApiResult<RequestDto> = safeApiCall {
        ApiServiceLocator.customer.getRequest(requestId)
    }

    suspend fun cancelRequest(requestId: String, reason: String = "Customer cancelled"): ApiResult<RequestDto> = safeApiCall {
        ApiServiceLocator.customer.cancelRequest(requestId, reason)
    }

    // ── Billing & Payment ────────────────────────────────────

    suspend fun getBilling(requestId: String): ApiResult<BillingDto> = safeApiCall {
        ApiServiceLocator.customer.getBilling(requestId)
    }

    suspend fun initiatePayment(
        billingId: String,
        phone: String,
        method: String = "mpesa"
    ): ApiResult<TransactionDto> = safeApiCall {
        ApiServiceLocator.customer.initiatePayment(InitiatePaymentRequest(billingId, phone, method))
    }

    // ── Ratings ──────────────────────────────────────────────

    suspend fun submitRating(
        requestId: String,
        rateeId: String,
        score: Int,
        comment: String? = null
    ): ApiResult<RatingDto> = safeApiCall {
        ApiServiceLocator.customer.submitRating(CreateRatingRequest(requestId, rateeId, score, comment))
    }

    // ── Notifications ─────────────────────────────────────────

    suspend fun getNotifications(unreadOnly: Boolean = false): ApiResult<List<NotificationDto>> = safeApiCall {
        ApiServiceLocator.customer.listNotifications(unreadOnly)
    }

    suspend fun markNotificationRead(notificationId: String): ApiResult<Unit> = safeApiCall {
        ApiServiceLocator.customer.markNotificationRead(notificationId)
    }
}
