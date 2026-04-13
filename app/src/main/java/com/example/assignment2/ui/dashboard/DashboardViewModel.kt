package com.example.assignment2.ui.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment2.data.model.DashboardEntity
import com.example.assignment2.data.repository.AppRepository
import kotlinx.coroutines.launch

// ViewModel responsible for fetching and managing dashboard data
class DashboardViewModel(private val repository: AppRepository) : ViewModel() {

    // LiveData holding the list of dashboard entities
    private val _dashboardItems = MutableLiveData<List<DashboardEntity>>()
    val dashboardItems: LiveData<List<DashboardEntity>> get() = _dashboardItems

    // LiveData to manage loading state
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    // LiveData to handle error messages
    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> get() = _errorMessage

    // Fetch data using the keypass obtained from Login
    fun fetchDashboardData(keypass: String) {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.getDashboardData(keypass)

            result.onSuccess { response ->
                _dashboardItems.value = response.entities
                _isLoading.value = false
            }.onFailure { error ->
                _errorMessage.value = error.message
                _isLoading.value = false
            }
        }
    }
}