package com.ashkey.errands.data.repository

// ============================================================
// FILE: data/repository/OrderRepository.kt
// PURPOSE: Single source of truth for app data.
//          Currently, returns hardcoded mock data matching the HTML.
//          In production this would call a Retrofit API or Room DB.
//
// KEY CONCEPT — Repository Pattern:
//   Fragments/ViewModels never touch raw data sources directly.
//   They ask the Repository, keeping UI code clean and testable.
// ============================================================


import com.ashkey.errands.data.model.*

object OrderRepository {

    /**
     * Returns the current customer's active and past orders.
     * Shown on Customer → Home (recent) and Customer → My Orders.
     */
    fun getCustomerOrders(): List<Order> = listOf(
        Order(
            id = "AE-2048",
            customerName = "Jane M.",
            customerInitials = "JM",
            serviceType = ServiceType.GROCERY,
            riderName = "Brian K.",
            status = OrderStatus.IN_TRANSIT,
            pickupLocation = "Naivas Westlands",
            dropoffLocation = "Lavington",
            distanceKm = 8.2,
            pricingKsh = 400
        ),
        Order(
            id = "AE-2046",
            customerName = "Jane M.",
            customerInitials = "JM",
            serviceType = ServiceType.SHOPPING,
            riderName = "Sarah W.",
            status = OrderStatus.DELIVERED,
            pickupLocation = "Sarit Centre",
            dropoffLocation = "Westlands",
            distanceKm = 3.1,
            pricingKsh = 650
        )
    )

    /**
     * Returns all orders — used by the Admin Dashboard "Live Orders" table.
     */
    fun getAllOrders(): List<Order> = listOf(
        Order("AE-2048", "Jane M.", "JM", ServiceType.GROCERY,
            "Brian K.", OrderStatus.IN_TRANSIT, "CBD", "Karen", 8.2, 400),
        Order("AE-2049", "Kevin O.", "KO", ServiceType.PARCEL,
            null, OrderStatus.PENDING, "CBD", "Karen", 12.5, 380),
        Order("AE-2046", "Amina M.", "AM", ServiceType.SHOPPING,
            "Sarah W.", OrderStatus.DELIVERED, "Sarit", "Lavington", 3.1, 650),
        Order("AE-2045", "Tom N.", "TN", ServiceType.QUEUE,
            "Ali H.", OrderStatus.DELIVERED, "Huduma", "Parklands", 2.0, 200)
    )

    /**
     * Returns orders available for drivers to accept.
     * Shown on Driver → Home screen.
     */
    fun getAvailableOrders(): List<Order> = getAllOrders()
        .filter { it.status == OrderStatus.PENDING }

    /**
     * Returns all registered riders — for Admin → Rider Management.
     */
    fun getRiders(): List<Rider> = listOf(
        Rider("R001", "Brian K.", "BK", RiderStatus.ONLINE, 7, 4.9f, 1850),
        Rider("R002", "Sarah W.", "SW", RiderStatus.ONLINE, 5, 4.8f, 1350),
        Rider("R003", "Ali H.", "AH", RiderStatus.ON_ERRAND, 4, 4.7f, 980),
        Rider("R004", "Fred M.", "FM", RiderStatus.OFFLINE, 0, 4.6f, 0)
    )

    /**
     * Returns the logged-in driver's weekly earnings breakdown.
     * Each Earning maps to one bar in the EarningsFragment chart.
     */
    fun getDriverEarnings(): List<Earning> = listOf(
        Earning("Monday",    1600, 65),
        Earning("Tuesday",   2100, 85),
        Earning("Wednesday", 1950, 79),
        Earning("Thursday",  2450, 99),
        Earning("Friday",    2400, 97),
        Earning("Today (Sat)", 1850, 75)
    )

    /**
     * Admin summary stats for the Dashboard header cards.
     * Returns a simple map for flexibility.
     */
    fun getAdminStats(): Map<String, String> = mapOf(
        "ordersToday"      to "142",
        "revenueToday"     to "Ksh 56,400",
        "activeRiders"     to "23",
        "completionRate"   to "97.2%"
    )
}


