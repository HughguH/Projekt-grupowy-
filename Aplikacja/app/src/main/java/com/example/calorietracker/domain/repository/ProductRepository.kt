package com.example.calorietracker.domain.repository

import com.example.calorietracker.domain.model.Product

interface ProductRepository {
    suspend fun createProduct(product: Product): Product
}