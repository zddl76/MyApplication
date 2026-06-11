package com.example.myapplication.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val price: Double,
    val originalPrice: Double = price,
    val imageUrl: String,
    val description: String,
    val category: String,
    val sales: Int = 0,
    val rating: Float = 4.5f
)
