package com.example.assignment2.data.network

import com.example.assignment2.data.model.DashboardResponse
import com.example.assignment2.data.model.LoginRequest
import com.example.assignment2.data.model.LoginResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    // Authenticate user to get keypass
    @POST("sydney/auth")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    // Fetch dashboard items using the provided keypass
    @GET("dashboard/{keypass}")
    suspend fun getDashboardData(@Path("keypass") keypass: String): DashboardResponse
}