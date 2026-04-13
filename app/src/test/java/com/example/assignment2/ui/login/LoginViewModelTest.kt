package com.example.assignment2.ui.login

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.assignment2.data.model.LoginRequest
import com.example.assignment2.data.model.LoginResponse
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
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    // Required to test LiveData synchronously
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    private lateinit var viewModel: LoginViewModel
    private lateinit var repository: AppRepository
    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setup() {
        // Set Coroutine dispatcher for testing
        Dispatchers.setMain(testDispatcher)

        // Mock the repository to fake API calls
        repository = mockk()
        viewModel = LoginViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `performLogin success updates loginResult with success state`() {
        // Arrange fake data
        val request = LoginRequest("s8131699", "Quoc Anh")
        val fakeResponse = LoginResponse("fake_keypass_123")

        // When ViewModel calls repository.login, fake return successfully
        coEvery { repository.login(request) } returns Result.success(fakeResponse)

        // Call func
        viewModel.performLogin(request)

        // Check result
        val result = viewModel.loginResult.getOrAwaitValue()
        assertTrue(result.isSuccess)
        assertEquals("fake_keypass_123", result.getOrNull()?.keypass)
    }

    @Test
    fun `performLogin failure updates loginResult with failure state`() {

        val request = LoginRequest("Wrong Name", "Wrong ID")
        val fakeException = Exception("Network Error")

        // When ViewModel calls repository.login, fake return failed
        coEvery { repository.login(request) } returns Result.failure(fakeException)


        viewModel.performLogin(request)


        val result = viewModel.loginResult.getOrAwaitValue()
        assertTrue(result.isFailure)
        assertEquals("Network Error", result.exceptionOrNull()?.message)
    }
}