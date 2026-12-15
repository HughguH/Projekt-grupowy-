package com.example.calorietracker.data.product

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Insert
    suspend fun insert(product: ProductEntity): Long

    @Delete
    suspend fun delete(product: ProductEntity)

    @Update
    suspend fun update(product: ProductEntity)

    @Query("SELECT * FROM products ORDER BY name COLLATE NOCASE, id")
    fun getAll(): Flow<List<ProductEntity>>

    @Query("SELECT * FROM products WHERE name LIKE '%' || :name || '%' ORDER BY name COLLATE NOCASE, id")
    fun search(name: String): Flow<List<ProductEntity>>
}
