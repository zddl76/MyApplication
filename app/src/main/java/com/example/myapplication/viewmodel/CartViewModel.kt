package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.ShopApplication
import com.example.myapplication.data.entity.CartItem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CartViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = (application as ShopApplication).repository

    val cartItems: StateFlow<List<CartItem>> = repository.getAllCartItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val cartCount: StateFlow<Int?> = repository.getCartCount()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    fun updateQuantity(item: CartItem, newQuantity: Int) {
        viewModelScope.launch {
            repository.updateCartItemQuantity(item, newQuantity)
        }
    }

    fun removeItem(item: CartItem) {
        viewModelScope.launch {
            repository.removeFromCart(item)
        }
    }

    fun checkout() {
        viewModelScope.launch {
            val items = cartItems.value
            if (items.isNotEmpty()) {
                val total = items.sumOf { it.productPrice * it.quantity }
                repository.placeOrder(items, total)
            }
        }
    }

    val totalPrice: Double
        get() = cartItems.value.sumOf { it.productPrice * it.quantity }

    val selectedCount: Int
        get() = cartItems.value.sumOf { it.quantity }
}
