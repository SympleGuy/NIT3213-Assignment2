package com.example.assignment2.di

import com.example.assignment2.data.repository.AppRepository
import org.koin.dsl.module

// Define Koin module for repositories
val repositoryModule = module {

    // Provide a single instance of AppRepository
    single { AppRepository(get()) }
}