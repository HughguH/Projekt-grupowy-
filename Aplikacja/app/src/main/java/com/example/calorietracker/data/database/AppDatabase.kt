package com.example.calorietracker.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.calorietracker.data.product.ProductDao
import com.example.calorietracker.data.product.ProductEntity

@Database(
    entities = [ProductEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao
}