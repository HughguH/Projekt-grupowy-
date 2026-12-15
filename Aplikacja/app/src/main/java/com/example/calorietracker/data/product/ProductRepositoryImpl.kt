package com.example.calorietracker.data.product

import com.example.calorietracker.domain.model.Product
import com.example.calorietracker.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProductRepositoryImpl(
    private val dao: ProductDao
) : ProductRepository {
    override suspend fun createProduct(product: Product): Product {
        val id = dao.insert(product.toEntity().copy(id = 0))
        return product.copy(id = id)
    }

    override suspend fun deleteProduct(product: Product) = dao.delete(product.toEntity())

    override suspend fun updateProduct(product: Product) = dao.update(product.toEntity())

    override fun getAllProducts(): Flow<List<Product>> =
        dao.getAll().map { products -> products.map(ProductEntity::toDomain) }

    override fun searchProducts(query: String): Flow<List<Product>> =
        dao.search(query.trim()).map { products -> products.map(ProductEntity::toDomain) }
}
