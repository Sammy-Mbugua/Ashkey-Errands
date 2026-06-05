package com.ashkey.errands.data.repository

// ============================================================
// FILE: data/repository/AuthRepository.kt
// PURPOSE: All authentication flows — register, login, logout,
//          token refresh. Saves tokens via TokenManager.
// ============================================================

import com.ashkey.errands.data.remote.ApiResult
import com.ashkey.errands.data.remote.api.ApiServiceLocator
import com.ashkey.errands.data.remote.dto.*
import com.ashkey.errands.data.remote.safeApiCall
import com.ashkey.errands.network.TokenManager

object AuthRepository {

    suspend fun register(
        email: String,
        phone: String,
        password: String,
        firstName: String,
        lastName: String,
        role: String = "customer"
    ): ApiResult<UserResponse> = safeApiCall {
        ApiServiceLocator.auth.register(
            UserCreateRequest(email, phone, password, firstName, lastName, role)
        )
    }

    suspend fun login(email: String, password: String): ApiResult<TokenResponse> {
        val result = safeApiCall {
            ApiServiceLocator.auth.login(UserLoginRequest(email, password))
        }
        if (result is ApiResult.Success) {
            TokenManager.save(result.data.accessToken, result.data.refreshToken)
        }
        return result
    }

    suspend fun refreshToken(): ApiResult<TokenResponse> {
        val refresh = TokenManager.refreshToken ?: return ApiResult.Error("No refresh token")
        val result = safeApiCall {
            ApiServiceLocator.auth.refresh(RefreshRequest(refresh))
        }
        if (result is ApiResult.Success) {
            TokenManager.save(result.data.accessToken, result.data.refreshToken)
        }
        return result
    }

    suspend fun me(): ApiResult<UserResponse> = safeApiCall {
        ApiServiceLocator.auth.me()
    }

    suspend fun logout(): ApiResult<Unit> {
        val result = safeApiCall { ApiServiceLocator.auth.logout() }
        TokenManager.clear()
        return result
    }
}
