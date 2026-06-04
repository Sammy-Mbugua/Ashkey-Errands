package com.ashkey.errands.data.model

// ============================================================
// FILE: data/model/Order.kt
// PURPOSE: Represents a single errand/delivery order.
//          Mirrors the order cards shown in Customer "My Orders",
//          Driver "Available Orders", and Admin "Live Orders" table.
//
// KEY CONCEPT — Data Class:
//   A Kotlin `data class` auto-generates equals(), hashCode(),
//   toString() and copy(). Perfect for immutable model objects.
// ============================================================


/**
 * Represents the lifecycle status of an order.
 * Used to determine badge color (green=Delivered, orange=Pending, etc.)
 */
enum class OrderStatus {
    PENDING,        // Waiting for a rider — badge: orange
    IN_TRANSIT,     // Rider picked up — badge: amber/warning
    DELIVERED,      // Completed — badge: green
    CANCELLED       // Cancelled — badge: red
}

/**
 * The type of errand requested.
 * Maps to the 5 service icons shown in the Customer Home grid.
 */
enum class ServiceType(val displayName: String, val emoji: String) {
    GROCERY("Grocery", "🛒"),
    PARCEL("Parcel", "📦"),
    SHOPPING("Shopping", "🛍️"),
    QUEUE("Queue", "👥"),
    OTHER("Other", "⚡")
}

/**
 * Core Order model.
 *
 * @param id          Unique order ID e.g. "AE-2048"
 * @param customerName Full name of the customer
 * @param customerInitials Two-letter avatar initials e.g. "JM"
 * @param serviceType The category of errand
 * @param riderName   Assigned rider name, null if unassigned
 * @param status      Current order lifecycle status
 * @param pickupLocation Human-readable pickup e.g. "CBD"
 * @param dropoffLocation Human-readable dropoff e.g. "Karen"
 * @param distanceKm  Delivery distance in kilometres
 * @param pricingKsh  Order value in Kenyan Shillings
 */
data class Order(
    val id: String,
    val customerName: String,
    val customerInitials: String,
    val serviceType: ServiceType,
    val riderName: String?,           // nullable — may not be assigned yet
    val status: OrderStatus,
    val pickupLocation: String,
    val dropoffLocation: String,
    val distanceKm: Double,
    val pricingKsh: Int
) {
    /**
     * Convenience property: formatted price string shown in UI.
     * Kotlin computed properties live inside the class body.
     */
    val formattedPrice: String get() = "Ksh $pricingKsh"

    /**
     * Returns the display-friendly route string, e.g. "CBD → Karen"
     */
    val routeLabel: String get() = "$pickupLocation → $dropoffLocation"
}



