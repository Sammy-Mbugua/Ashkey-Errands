package com.ashkey.errands.data.model

// ============================================================
// FILE: data/model/Rider.kt
// PURPOSE: Represents a delivery rider/driver.
//          Used in the Driver panel and Admin → Rider Management.
// ============================================================


enum class RiderStatus(val label: String) {
    ONLINE("Online"),       // Green dot — available for orders
    ON_ERRAND("On errand"), // Orange dot — currently delivering
    OFFLINE("Offline")      // Grey dot — not available
}

/**
 * @param id         Unique rider ID
 * @param name       Full display name e.g. "Brian K."
 * @param initials   Avatar letters e.g. "BK"
 * @param status     Current availability status
 * @param ordersToday Number of completed orders today
 * @param rating     Average star rating (0.0–5.0)
 * @param earningsKsh Today's earnings in KES
 */
data class Rider(
    val id: String,
    val name: String,
    val initials: String,
    val status: RiderStatus,
    val ordersToday: Int,
    val rating: Float,
    val earningsKsh: Int
) {
    val formattedEarnings: String get() = "Ksh ${earningsKsh.toString().reversed()
        .chunked(3).joinToString(",").reversed()}"

    val ratingDisplay: String get() = "⭐ $rating"
}


