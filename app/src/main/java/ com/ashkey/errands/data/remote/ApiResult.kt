package com.ashkey.errands.data.remote

// ============================================================
// FILE: data/remote/ApiResult.kt
// PURPOSE: Sealed class wrapping every API response.
//          ViewModels observe ApiResult and handle Success / Error.
// ============================================================

sealed class ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>()
    data class Error(val message: String, val code: Int? = null) : ApiResult<Nothing>()
    object Loading : ApiResult<Nothing>()
}

/** Convenience: execute a suspend API call and wrap the result */
suspend fun <T> safeApiCall(call: suspend () -> retrofit2.Response<T>): ApiResult<T> {
    return try {
        val response = call()
        if (response.isSuccessful) {
            val body = response.body()
            if (body != null) {
                ApiResult.Success(body)
            } else {
                ApiResult.Error("Empty response body", response.code())
            }
        } else {
            val errorBody = response.errorBody()?.string() ?: "Unknown error"
            ApiResult.Error(errorBody, response.code())
        }
    } catch (e: Exception) {
        ApiResult.Error(e.message ?: "Network error")
    }
}
