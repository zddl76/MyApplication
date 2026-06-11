package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.ShopApplication
import com.example.myapplication.data.entity.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = (application as ShopApplication).repository

    private val _product = MutableStateFlow<Product?>(null)
    val product = _product.asStateFlow()

    fun loadProduct(productId: Int) {
        viewModelScope.launch {
            _product.value = repository.getProductById(productId)
        }
    }

    fun addToCart() {
        _product.value?.let { product ->
            viewModelScope.launch {
                repository.addToCart(product)
            }
        }
    }
}
