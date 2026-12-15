package com.example.calorietracker.data

import com.example.calorietracker.domain.model.Product
import com.example.calorietracker.domain.repository.ProductRepository

/*
Poglądowe tylko żebyście wiedzieli jak w koin dodawać
* */
class PogladoweImpl: ProductRepository {
    override suspend fun createProduct(product: Product): Product {
        TODO("Not yet implemented")
    }
}