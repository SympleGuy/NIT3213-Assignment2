package com.example.assignment2.di

import com.example.assignment2.ui.dashboard.DashboardViewModel
import com.example.assignment2.ui.login.LoginViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module


// Define Koin module specifically for ViewModels
val viewModelModule = module {

    // Inject AppRepository into LoginViewModel automatically
    viewModelOf(::LoginViewModel)
    viewModelOf(::DashboardViewModel)
}