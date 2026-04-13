package com.example.assignment2.data.repository

import com.example.assignment2.data.model.DashboardResponse
import com.example.assignment2.data.model.LoginRequest
import com.example.assignment2.data.model.LoginResponse
import com.example.assignment2.data.network.ApiService
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AppRepositoryTest {

    private lateinit var apiService: ApiService
    private lateinit var repository: AppRepository

    @Before
    fun setup() {
        apiService = mockk()
        repository = AppRepository(apiService)
    }

    @Test
    fun `login success returns Result success`() = runBlocking {
        // Arrange
        val request = LoginRequest("s8131699", "Quoc Anh")
        val response = LoginResponse("fake_keypass_123")

        coEvery { apiService.login(request) } returns response

        // Act
        val result = repository.login(request)

        // Assert
        assertTrue(result.isSuccess)
        assertEquals("fake_keypass_123", result.getOrNull()?.keypass)
    }

    @Test
    fun `login failure returns Result failure`() = runBlocking {
        // Arrange
        val request = LoginRequest("Wrong", "ID")
        val exception = Exception("Network Error")
        //
        coEvery { apiService.login(request) } throws exception

        // Act
        val result = repository.login(request)

        // Assert
        assertTrue(result.isFailure)
        assertEquals("Network Error", result.exceptionOrNull()?.message)
    }

    @Test
    fun `getDashboardData success returns Result success`() = runBlocking {
        // Arrange
        val keypass = "valid_keypass"
        val response = DashboardResponse(emptyList(), 0)
        coEvery { apiService.getDashboardData(keypass) } returns response

        // Act
        val result = repository.getDashboardData(keypass)

        // Assert
        assertTrue(result.isSuccess)
        assertEquals(0, result.getOrNull()?.entityTotal)
    }

    @Test
    fun `getDashboardData failure returns Result failure`() = runBlocking {
        // Arrange
        val keypass = "invalid_keypass"
        val exception = Exception("Unauthorized")
        coEvery { apiService.getDashboardData(keypass) } throws exception

        // Act
        val result = repository.getDashboardData(keypass)

        // Assert
        assertTrue(result.isFailure)
        assertEquals("Unauthorized", result.exceptionOrNull()?.message)
    }
}