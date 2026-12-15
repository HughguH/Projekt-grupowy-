package com.example.calorietracker.domain.model

data class Product(
    val name: String,
    val ean: String? = null,
    val calories: Double,
    val protein: Double,
    val fat: Double,
    val carbohydrates: Double,
    val baseUnit: String = "100g",
    val id: Long = 0
)
