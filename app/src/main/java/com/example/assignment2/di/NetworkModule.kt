package com.example.assignment2.di

import com.example.assignment2.data.network.ApiService
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Define Koin module for network dependencies
val networkModule = module {

    // Provide a single instance of Retrofit
    single {
        Retrofit.Builder()
            .baseUrl("https://nit3213api.onrender.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // Provide a single instance of ApiService
    single {
        // Retrieve the Retrofit instance to create ApiService
        get<Retrofit>().create(ApiService::class.java)
    }
}
