package com.ashkey.errands.utils

// ============================================================
// FILE: utils/Extensions.kt
// PURPOSE: Reusable Kotlin extension functions that replace the
//          small JS helper functions in the HTML (toast(), etc.)
//
// KEY CONCEPT — Extension Functions:
//   Kotlin lets you add new functions to existing classes without
//   subclassing. `fun Context.showToast(...)` works on any Activity
//   or Fragment that has a Context.
// ============================================================

import android.content.Context
import android.widget.Toast
import androidx.fragment.app.Fragment

/**
 * Show a short Toast from any Context (Activity, Application, etc.)
 * Equivalent to the HTML: function toast(msg) { ... }
 */
fun Context.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}

/**
 * Convenience overload so Fragments can call showToast() directly
 * without writing requireContext() every time.
 */
fun Fragment.showToast(message: String) {
    requireContext().showToast(message)
}

/**
 * Format an integer as a Kenyan Shillings string with comma separator.
 * e.g. 12350 → "Ksh 12,350"
 */
fun Int.toKsh(): String {
    val formatted = String.format("%,d", this)
    return "Ksh $formatted"
}

/**
 * Capitalises only the first letter of a string — handy for status labels.
 */
fun String.capitalizeFirst(): String =
    this.replaceFirstChar { it.uppercaseChar() }


