package com.example.calorietracker.domain.repository

import com.example.calorietracker.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    suspend fun createProduct(product: Product): Product
    suspend fun deleteProduct(product: Product)
    suspend fun updateProduct(product: Product)
    fun getAllProducts(): Flow<List<Product>>
    fun searchProducts(query: String): Flow<List<Product>>
}
