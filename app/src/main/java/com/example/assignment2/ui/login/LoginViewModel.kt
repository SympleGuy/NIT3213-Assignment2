package com.example.assignment2.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment2.data.model.LoginRequest
import com.example.assignment2.data.model.LoginResponse
import com.example.assignment2.data.repository.AppRepository
import kotlinx.coroutines.launch

// ViewModel responsible for handling user authentication logic
class LoginViewModel(private val repository: AppRepository) : ViewModel() {

    // LiveData to hold the result of the login operation (Success or Failure)
    private val _loginResult = MutableLiveData<Result<LoginResponse>>()
    val loginResult: LiveData<Result<LoginResponse>> get() = _loginResult

    // LiveData to manage the loading state (e.g., showing a progress bar)
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    // Function to execute the login API call
    fun performLogin(request: LoginRequest) {
        // Set loading state to true before making the API call
        _isLoading.value = true

        // Launch a coroutine in the ViewModel scope to run the network request asynchronously
        viewModelScope.launch {
            val result = repository.login(request)
            // Post the result to the UI
            _loginResult.value = result
            // Set loading state back to false
            _isLoading.value = false
        }
    }
}