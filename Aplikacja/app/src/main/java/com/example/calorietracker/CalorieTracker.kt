package com.example.calorietracker

import android.app.Application
import com.example.calorietracker.di.dataModule
import com.example.calorietracker.di.domainModule
import com.example.calorietracker.di.uiModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class CalorieTracker: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@CalorieTracker)
            modules(uiModule, domainModule, dataModule)
        }
    }
}