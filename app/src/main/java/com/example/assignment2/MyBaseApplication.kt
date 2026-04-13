package com.example.assignment2

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import com.example.assignment2.di.networkModule
import com.example.assignment2.di.repositoryModule
import com.example.assignment2.di.viewModelModule

class MyBaseApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        // Start Koin
        startKoin {
            androidLogger()
            androidContext(this@MyBaseApplication)
            // Register all dependency modules
            modules(networkModule, repositoryModule, viewModelModule)
        }
    }
}