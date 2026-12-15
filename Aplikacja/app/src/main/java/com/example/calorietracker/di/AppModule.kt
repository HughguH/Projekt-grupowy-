package com.example.calorietracker.di

import com.example.calorietracker.UI.screens.przykladowy.ViewModelPrzykald
import com.example.calorietracker.data.PogladoweImpl
import com.example.calorietracker.domain.repository.ProductRepository
import com.example.calorietracker.domain.usecase.CreateProductUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module


val dataModule = module {
    single<ProductRepository> { PogladoweImpl() }
}
val domainModule = module{
    factoryOf(::CreateProductUseCase)
}
val uiModule = module{
    viewModelOf(::ViewModelPrzykald)
}