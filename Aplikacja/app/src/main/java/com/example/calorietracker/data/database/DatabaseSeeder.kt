package com.example.calorietracker.data.database

import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

object DatabaseSeeder : RoomDatabase.Callback() {
    override fun onCreate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            INSERT INTO products (name, calories, protein, fat, carbohydrates, baseUnit)
            VALUES
                ('Jabłko', 52, 0.3, 0.2, 14, '100g'),
                ('Banan', 89, 1.1, 0.3, 23, '100g'),
                ('Gruszka', 57, 0.4, 0.1, 15, '100g'),
                ('Pomarańcza', 47, 0.9, 0.1, 12, '100g'),
                ('Truskawki', 32, 0.7, 0.3, 7.7, '100g'),
                ('Maliny', 52, 1.2, 0.7, 12, '100g'),
                ('Pomidor', 18, 0.9, 0.2, 3.9, '100g'),
                ('Ogórek', 15, 0.7, 0.1, 3.6, '100g'),
                ('Marchew', 41, 0.9, 0.2, 9.6, '100g'),
                ('Brokuł', 34, 2.8, 0.4, 6.6, '100g'),
                ('Ziemniaki', 77, 2, 0.1, 17, '100g'),
                ('Papryka czerwona', 31, 1, 0.3, 6, '100g'),
                ('Płatki owsiane', 379, 13, 6.5, 68, '100g'),
                ('Ryż biały suchy', 365, 7, 0.7, 80, '100g'),
                ('Kasza gryczana sucha', 343, 13, 3.4, 72, '100g'),
                ('Makaron pszenny suchy', 371, 13, 1.5, 75, '100g'),
                ('Chleb żytni', 259, 8.5, 3.3, 48, '100g'),
                ('Jajko kurze', 143, 12.6, 9.5, 0.7, '100g'),
                ('Pierś z kurczaka', 120, 22.5, 2.6, 0, '100g'),
                ('Łosoś', 208, 20, 13, 0, '100g'),
                ('Dorsz', 82, 18, 0.7, 0, '100g'),
                ('Jogurt naturalny', 61, 3.5, 3.3, 4.7, '100g'),
                ('Twaróg chudy', 99, 20, 0.5, 3.5, '100g'),
                ('Ser gouda', 356, 25, 27, 2.2, '100g'),
                ('Tofu', 76, 8, 4.8, 1.9, '100g'),
                ('Soczewica gotowana', 116, 9, 0.4, 20, '100g'),
                ('Ciecierzyca gotowana', 164, 8.9, 2.6, 27, '100g'),
                ('Migdały', 579, 21, 50, 22, '100g'),
                ('Orzechy włoskie', 654, 15, 65, 14, '100g'),
                ('Oliwa z oliwek', 884, 0, 100, 0, '100g')
            """.trimIndent()
        )
    }
}
