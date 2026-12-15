package com.example.calorietracker.domain.usecase

import com.example.calorietracker.domain.model.AppError
import com.example.calorietracker.domain.model.Product
import com.example.calorietracker.domain.repository.ProductRepository
import com.example.calorietracker.domain.result.OperationResult
import kotlinx.coroutines.CancellationException

class CreateProductUseCase(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(product: Product): OperationResult<Product> {
        if(product.name.isBlank() ){
            return OperationResult.Failure(
                AppError.Validation(
                    message = "Musi istnieć jakaś nazwa dzbanie"
                )
            )
        }
        if(
            product.calories < 0 ||
            product.protein < 0 ||
            product.fat < 0 ||
            product.carbohydrates < 0
        ) return OperationResult.Failure(AppError.Validation(
            message = "Ty a wiesz że nie mogą być ujemne wartości tutaj xd"
        ))
        return try {
            val createdProduct = repository.createProduct(product)

            OperationResult.Success(createdProduct)

        }  catch (e: CancellationException){
            throw e
        }catch (e: Exception) {
            OperationResult.Failure(
                AppError.Database(
                    e.message ?: "Failed to create product"
                )
            )
        }

    }
}