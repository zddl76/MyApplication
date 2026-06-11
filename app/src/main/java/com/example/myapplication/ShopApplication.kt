package com.example.myapplication

import android.app.Application
import com.example.myapplication.data.AppDatabase
import com.example.myapplication.repository.ShopRepository

class ShopApplication : Application() {
    lateinit var repository: ShopRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val database = AppDatabase.getInstance(this)
        repository = ShopRepository(
            productDao = database.productDao(),
            cartDao = database.cartDao(),
            orderDao = database.orderDao()
        )
    }
}
