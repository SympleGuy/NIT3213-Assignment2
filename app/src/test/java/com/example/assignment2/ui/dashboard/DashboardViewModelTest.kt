package com.example.assignment2.ui.dashboard

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.assignment2.data.model.DashboardEntity
import com.example.assignment2.data.model.DashboardResponse
import com.example.assignment2.data.repository.AppRepository
import com.example.assignment2.getOrAwaitValue
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DashboardViewModelTest {
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var viewModel: DashboardViewModel
    private lateinit var repository: AppRepository
    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        repository = mockk()
        viewModel = DashboardViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `fetchDashboardData success updates dashboardItems list`() {
        // Arrange
        val keypass = "test_keypass"
        val mockEntity = DashboardEntity("WW2", 1939, 1945, "Global", "Churchill", "A war")
        val mockResponse = DashboardResponse(listOf(mockEntity), 1)

        coEvery { repository.getDashboardData(keypass) } returns Result.success(mockResponse)

        // Act
        viewModel.fetchDashboardData(keypass)

        // Assert
        val items = viewModel.dashboardItems.getOrAwaitValue()
        assertEquals(1, items.size)
        assertEquals("WW2", items[0].event)

        val isLoading = viewModel.isLoading.getOrAwaitValue()
        assertEquals(false, isLoading)
    }

    @Test
    fun `fetchDashboardData failure updates errorMessage`() {
        // Arrange
        val keypass = "invalid_keypass"
        coEvery { repository.getDashboardData(keypass) } returns Result.failure(Exception("API Error"))

        // Act
        viewModel.fetchDashboardData(keypass)

        // Assert
        val errorMsg = viewModel.errorMessage.getOrAwaitValue()
        assertEquals("API Error", errorMsg)
    }
}