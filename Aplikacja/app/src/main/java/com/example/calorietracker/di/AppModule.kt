package com.example.calorietracker.di

import com.example.calorietracker.UI.screens.przykladowy.ViewModelPrzykald
import com.example.calorietracker.domain.repository.ProductRepository
import com.example.calorietracker.domain.usecase.CreateProductUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import androidx.room.Room
import org.koin.android.ext.koin.androidContext
import com.example.calorietracker.data.database.AppDatabase
import com.example.calorietracker.data.database.DatabaseSeeder
import com.example.calorietracker.data.product.ProductRepositoryImpl

val dataModule = module {

    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "calories.db"
        ).addCallback(DatabaseSeeder).build()
    }

    single {
        get<AppDatabase>().productDao()
    }

    single<ProductRepository> {
        ProductRepositoryImpl(get())
    }
}
val domainModule = module{
    factoryOf(::CreateProductUseCase)
}
val uiModule = module{
    viewModelOf(::ViewModelPrzykald)
}
