package com.ashkey.errands.network

// ============================================================
// FILE: network/TokenManager.kt
// PURPOSE: Stores / retrieves JWT access + refresh tokens from
//          SharedPreferences. Initialise once in Application.onCreate().
// ============================================================

import android.content.Context
import android.content.SharedPreferences

object TokenManager {

    private const val PREFS_NAME = "ashkey_prefs"
    private const val KEY_ACCESS  = "access_token"
    private const val KEY_REFRESH = "refresh_token"

    private lateinit var prefs: SharedPreferences

    /** Call once from your Application class or MainActivity.onCreate() */
    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    var accessToken: String?
        get() = prefs.getString(KEY_ACCESS, null)
        set(value) = prefs.edit().putString(KEY_ACCESS, value).apply()

    var refreshToken: String?
        get() = prefs.getString(KEY_REFRESH, null)
        set(value) = prefs.edit().putString(KEY_REFRESH, value).apply()

    fun save(access: String, refresh: String) {
        accessToken  = access
        refreshToken = refresh
    }

    fun clear() {
        prefs.edit().remove(KEY_ACCESS).remove(KEY_REFRESH).apply()
    }

    fun isLoggedIn(): Boolean = accessToken != null
}
