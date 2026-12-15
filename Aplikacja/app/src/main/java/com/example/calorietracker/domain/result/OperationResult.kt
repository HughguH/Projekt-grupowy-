package com.example.calorietracker.domain.result

import com.example.calorietracker.domain.model.AppError

interface OperationResult<out T> {
    data class Success<T>(
        val data: T
    ) : OperationResult<T>

    data class Failure(
        val error: AppError
    ) : OperationResult<Nothing>
}