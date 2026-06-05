package com.ashkey.errands.data.repository

// ============================================================
// FILE: data/repository/AdminRepository.kt
// ============================================================

import com.ashkey.errands.data.remote.ApiResult
import com.ashkey.errands.data.remote.api.ApiServiceLocator
import com.ashkey.errands.data.remote.dto.*
import com.ashkey.errands.data.remote.safeApiCall

object AdminRepository {

    suspend fun getStats(): ApiResult<Map<String, Any>> = safeApiCall {
        ApiServiceLocator.admin.getDashboardStats()
    }

    suspend fun getAllOrders(): ApiResult<List<RequestDto>> = safeApiCall {
        ApiServiceLocator.admin.listEscalated()           // escalated view for admin table
    }

    suspend fun listUsers(role: String? = null): ApiResult<List<UserResponse>> = safeApiCall {
        ApiServiceLocator.admin.listUsers(role)
    }

    suspend fun deactivateUser(userId: String): ApiResult<Unit> = safeApiCall {
        ApiServiceLocator.admin.deactivateUser(userId)
    }

    suspend fun assignRider(requestId: String, riderId: String): ApiResult<AssignmentDto> = safeApiCall {
        ApiServiceLocator.admin.assignRider(AdminAssignRiderRequest(requestId, riderId))
    }
}
