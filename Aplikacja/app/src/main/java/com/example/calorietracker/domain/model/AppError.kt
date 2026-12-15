package com.example.calorietracker.domain.model

sealed interface AppError {
    data class Validation(
        val message: String
    ) : AppError

    data class Database(
        val message: String
    ) : AppError

    data object NotFound : AppError

    data object Unknown : AppError
}