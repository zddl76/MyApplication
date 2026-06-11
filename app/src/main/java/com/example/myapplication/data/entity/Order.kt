package com.example.myapplication.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class Order(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val itemsJson: String,
    val totalPrice: Double,
    val status: String = "待发货",
    val createTime: Long = System.currentTimeMillis()
)
