package com.ashkey.errands.data.remote.dto

// ============================================================
// FILE: data/remote/dto/ApiModels.kt
// PURPOSE: Data Transfer Objects matching the OpenAPI schema.
//          These map 1-to-1 to JSON fields returned by the API.
//          Gson uses @SerializedName for snake_case → camelCase.
// ============================================================

import com.google.gson.annotations.SerializedName

// ─── Auth ────────────────────────────────────────────────────

data class UserCreateRequest(
    val email: String,
    val phone: String,
    val password: String,
    @SerializedName("first_name") val firstName: String,
    @SerializedName("last_name")  val lastName: String,
    val role: String = "customer"
)

data class UserLoginRequest(
    val email: String,
    val password: String
)

data class TokenResponse(
    @SerializedName("access_token")  val accessToken: String,
    @SerializedName("refresh_token") val refreshToken: String,
    @SerializedName("token_type")    val tokenType: String = "bearer"
)

data class RefreshRequest(
    @SerializedName("refresh_token") val refreshToken: String
)

data class UserResponse(
    val id: String,
    val email: String,
    val phone: String,
    val role: String?,
    @SerializedName("is_active")   val isActive: Boolean,
    @SerializedName("is_verified") val isVerified: Boolean,
    @SerializedName("created_at")  val createdAt: String,
    val profile: ProfileDto?,
    val roles: List<String> = emptyList()
)

// ─── Profile ─────────────────────────────────────────────────

data class ProfileDto(
    val id: String,
    @SerializedName("user_id")       val userId: String,
    @SerializedName("first_name")    val firstName: String,
    @SerializedName("last_name")     val lastName: String,
    @SerializedName("avatar_url")    val avatarUrl: String?,
    @SerializedName("vehicle_type")  val vehicleType: String?,
    @SerializedName("vehicle_plate") val vehiclePlate: String?,
    @SerializedName("is_available")  val isAvailable: Boolean,
    @SerializedName("rating_avg")    val ratingAvg: Double,
    @SerializedName("rating_count")  val ratingCount: Int,
    @SerializedName("total_trips")   val totalTrips: Int,
    @SerializedName("wallet_balance") val walletBalance: String
)

data class UpdateProfileRequest(
    @SerializedName("first_name")    val firstName: String? = null,
    @SerializedName("last_name")     val lastName: String? = null,
    @SerializedName("avatar_url")    val avatarUrl: String? = null,
    @SerializedName("vehicle_type")  val vehicleType: String? = null,
    @SerializedName("vehicle_plate") val vehiclePlate: String? = null,
    @SerializedName("national_id")   val nationalId: String? = null
)

// ─── Fare Estimate ───────────────────────────────────────────

data class FareEstimateDto(
    @SerializedName("distance_km")       val distanceKm: Double,
    @SerializedName("estimated_minutes") val estimatedMinutes: Int,
    @SerializedName("estimated_fare")    val estimatedFare: String,
    val breakdown: Map<String, Any>
)

// ─── Ride Requests ───────────────────────────────────────────

data class CreateRideRequest(
    @SerializedName("request_type")       val requestType: String,          // "ride" | "delivery"
    @SerializedName("pickup_latitude")    val pickupLatitude: Double,
    @SerializedName("pickup_longitude")   val pickupLongitude: Double,
    @SerializedName("pickup_address")     val pickupAddress: String,
    @SerializedName("dropoff_latitude")   val dropoffLatitude: Double,
    @SerializedName("dropoff_longitude")  val dropoffLongitude: Double,
    @SerializedName("dropoff_address")    val dropoffAddress: String,
    @SerializedName("preferred_rider_id") val preferredRiderId: String? = null,
    @SerializedName("package_description") val packageDescription: String? = null,
    @SerializedName("recipient_name")     val recipientName: String? = null,
    @SerializedName("recipient_phone")    val recipientPhone: String? = null
)

data class RequestDto(
    val id: String,
    @SerializedName("customer_id")       val customerId: String,
    @SerializedName("request_type")      val requestType: String,
    @SerializedName("request_status")    val requestStatus: String,
    @SerializedName("pickup_address")    val pickupAddress: String,
    @SerializedName("dropoff_address")   val dropoffAddress: String,
    @SerializedName("distance_km")       val distanceKm: Double?,
    @SerializedName("estimated_minutes") val estimatedMinutes: Int?,
    @SerializedName("estimated_fare")    val estimatedFare: String?,
    @SerializedName("final_fare")        val finalFare: String?,
    @SerializedName("created_at")        val createdAt: String,
    @SerializedName("accepted_at")       val acceptedAt: String?,
    @SerializedName("completed_at")      val completedAt: String?
)

// ─── Billing & Payments ──────────────────────────────────────

data class BillingDto(
    val id: String,
    @SerializedName("request_id")      val requestId: String,
    @SerializedName("base_fare")       val baseFare: String,
    @SerializedName("distance_charge") val distanceCharge: String,
    @SerializedName("time_charge")     val timeCharge: String,
    @SerializedName("surge_charge")    val surgeCharge: String,
    val discount: String,
    @SerializedName("total_amount")    val totalAmount: String,
    @SerializedName("billing_status")  val billingStatus: String,
    @SerializedName("payment_method")  val paymentMethod: String?,
    @SerializedName("paid_at")         val paidAt: String?,
    @SerializedName("rider_earnings")  val riderEarnings: String?
)

data class InitiatePaymentRequest(
    @SerializedName("billing_id")      val billingId: String,
    val phone: String,
    @SerializedName("payment_method")  val paymentMethod: String = "mpesa"
)

data class TransactionDto(
    val id: String,
    @SerializedName("billing_id")               val billingId: String,
    val amount: String,
    @SerializedName("payment_method")            val paymentMethod: String,
    @SerializedName("transaction_status")        val transactionStatus: String,
    @SerializedName("mpesa_checkout_request_id") val mpesaCheckoutRequestId: String?,
    @SerializedName("mpesa_receipt_number")      val mpesaReceiptNumber: String?,
    @SerializedName("created_at")               val createdAt: String
)

// ─── Ratings ─────────────────────────────────────────────────

data class CreateRatingRequest(
    @SerializedName("request_id") val requestId: String,
    @SerializedName("ratee_id")   val rateeId: String,
    val score: Int,
    val comment: String? = null
)

data class RatingDto(
    val id: String,
    @SerializedName("request_id") val requestId: String,
    @SerializedName("rater_id")   val raterId: String,
    @SerializedName("ratee_id")   val rateeId: String,
    val score: Int,
    val comment: String?,
    @SerializedName("created_at") val createdAt: String
)

// ─── Rider (Driver side) ─────────────────────────────────────

data class RiderAvailabilityRequest(
    @SerializedName("is_available") val isAvailable: Boolean,
    val latitude: Double,
    val longitude: Double
)

data class LocationUpdateRequest(
    val latitude: Double,
    val longitude: Double,
    val heading: Double? = null,
    val accuracy: Double? = null
)

data class AssignmentDto(
    val id: String,
    @SerializedName("request_id")       val requestId: String,
    @SerializedName("rider_id")         val riderId: String,
    @SerializedName("assignment_status") val assignmentStatus: String,
    @SerializedName("attempt_number")   val attemptNumber: Int,
    @SerializedName("created_at")       val createdAt: String
)

data class AssignmentResponseRequest(
    val accept: Boolean,
    @SerializedName("rejection_reason") val rejectionReason: String? = null
)

// ─── Notifications ───────────────────────────────────────────

data class NotificationDto(
    val id: String,
    @SerializedName("notification_type") val notificationType: String,
    val title: String,
    val body: String,
    @SerializedName("is_read")   val isRead: Boolean,
    @SerializedName("created_at") val createdAt: String
)

// ─── Admin ───────────────────────────────────────────────────

data class PricingConfigDto(
    val id: String,
    @SerializedName("request_type")    val requestType: String,
    @SerializedName("vehicle_type")    val vehicleType: String,
    @SerializedName("base_fare")       val baseFare: String,
    @SerializedName("per_km_rate")     val perKmRate: String,
    @SerializedName("per_minute_rate") val perMinuteRate: String,
    @SerializedName("minimum_fare")    val minimumFare: String,
    @SerializedName("surge_multiplier") val surgeMultiplier: Double,
    @SerializedName("is_active")       val isActive: Boolean
)

data class AdminAssignRiderRequest(
    @SerializedName("request_id") val requestId: String,
    @SerializedName("rider_id")   val riderId: String
)

data class AdminStatsResponse(
    @SerializedName("orders_today")     val ordersToday: Int?,
    @SerializedName("revenue_today")    val revenueToday: String?,
    @SerializedName("active_riders")    val activeRiders: Int?,
    @SerializedName("completion_rate")  val completionRate: String?
)
