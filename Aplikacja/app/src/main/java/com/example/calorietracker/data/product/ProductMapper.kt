package com.example.calorietracker.data.product

import com.example.calorietracker.domain.model.Product

fun ProductEntity.toDomain() = Product(
    id = id,
    name = name,
    ean = ean,
    calories = calories,
    protein = protein,
    fat = fat,
    carbohydrates = carbohydrates,
    baseUnit = baseUnit
)

fun Product.toEntity() = ProductEntity(
    id = id,
    name = name,
    ean = ean,
    calories = calories,
    protein = protein,
    fat = fat,
    carbohydrates = carbohydrates,
    baseUnit = baseUnit
)
