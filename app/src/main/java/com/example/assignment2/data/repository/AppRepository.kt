package com.example.assignment2.data.repository

import com.example.assignment2.data.model.DashboardResponse
import com.example.assignment2.data.model.LoginRequest
import com.example.assignment2.data.model.LoginResponse
import com.example.assignment2.data.network.ApiService

// Repository class to handle data operations
class AppRepository(private val apiService: ApiService) {

    // Call login API and handle success/failure state
    suspend fun login(request: LoginRequest): Result<LoginResponse>{
        return try {
            val response = apiService.login(request)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Call dashboard API and handle success/failure state
    suspend fun getDashboardData(keypass: String): Result<DashboardResponse> {
        return try {
            val response = apiService.getDashboardData(keypass)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

}