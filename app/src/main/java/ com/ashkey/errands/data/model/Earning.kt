package com.ashkey.errands.data.model

// ============================================================
// FILE: data/model/Earning.kt
// PURPOSE: Represents daily earnings for the Driver Earnings screen.
//          Each item becomes one bar in the horizontal bar chart.
// ============================================================


/**
 * @param dayLabel  Day name shown in UI e.g. "Monday", "Today (Sat)"
 * @param amountKsh Earnings for that day
 * @param percentage Relative fill percentage for the bar (0–100)
 */
data class Earning(
    val dayLabel: String,
    val amountKsh: Int,
    val percentage: Int       // drives the bar width, 0–100
) {
    val formattedAmount: String get() = "Ksh ${
        amountKsh.toString().reversed().chunked(3).joinToString(",").reversed()
    }"
}


