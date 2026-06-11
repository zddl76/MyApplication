package com.example.myapplication.repository

import com.example.myapplication.data.dao.CartDao
import com.example.myapplication.data.dao.OrderDao
import com.example.myapplication.data.dao.ProductDao
import com.example.myapplication.data.entity.CartItem
import com.example.myapplication.data.entity.Order
import com.example.myapplication.data.entity.Product
import kotlinx.coroutines.flow.Flow
import org.json.JSONArray
import org.json.JSONObject

class ShopRepository(
    private val productDao: ProductDao,
    private val cartDao: CartDao,
    private val orderDao: OrderDao
) {
    fun getAllProducts(): Flow<List<Product>> = productDao.getAllProducts()

    fun getProductsByCategory(category: String): Flow<List<Product>> =
        productDao.getProductsByCategory(category)

    fun searchProducts(query: String): Flow<List<Product>> =
        productDao.searchProducts(query)

    suspend fun getProductById(id: Int): Product? = productDao.getProductById(id)

    fun getAllCategories(): Flow<List<String>> = productDao.getAllCategories()

    fun getAllCartItems(): Flow<List<CartItem>> = cartDao.getAllCartItems()

    fun getCartCount(): Flow<Int?> = cartDao.getCartCount()

    suspend fun addToCart(product: Product) {
        val existing = cartDao.getCartItemByProductId(product.id)
        if (existing != null) {
            cartDao.update(existing.copy(quantity = existing.quantity + 1))
        } else {
            cartDao.insert(
                CartItem(
                    productId = product.id,
                    productName = product.name,
                    productPrice = product.price,
                    productImageUrl = product.imageUrl,
                    quantity = 1
                )
            )
        }
    }

    suspend fun updateCartItemQuantity(item: CartItem, quantity: Int) {
        if (quantity <= 0) {
            cartDao.delete(item)
        } else {
            cartDao.update(item.copy(quantity = quantity))
        }
    }

    suspend fun removeFromCart(item: CartItem) = cartDao.delete(item)

    suspend fun clearCart() = cartDao.clearAll()

    fun getAllOrders(): Flow<List<Order>> = orderDao.getAllOrders()

    suspend fun placeOrder(items: List<CartItem>, totalPrice: Double) {
        val jsonArray = JSONArray()
        items.forEach { item ->
            val obj = JSONObject()
            obj.put("productId", item.productId)
            obj.put("productName", item.productName)
            obj.put("productPrice", item.productPrice)
            obj.put("productImageUrl", item.productImageUrl)
            obj.put("quantity", item.quantity)
            jsonArray.put(obj)
        }
        orderDao.insert(
            Order(
                itemsJson = jsonArray.toString(),
                totalPrice = totalPrice,
                status = "待发货"
            )
        )
        cartDao.clearAll()
    }

    data class OrderItem(
        val productId: Int,
        val productName: String,
        val productPrice: Double,
        val productImageUrl: String,
        val quantity: Int
    )

    fun parseOrderItems(order: Order): List<OrderItem> {
        val items = mutableListOf<OrderItem>()
        val jsonArray = JSONArray(order.itemsJson)
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            items.add(
                OrderItem(
                    productId = obj.getInt("productId"),
                    productName = obj.getString("productName"),
                    productPrice = obj.getDouble("productPrice"),
                    productImageUrl = obj.getString("productImageUrl"),
                    quantity = obj.getInt("quantity")
                )
            )
        }
        return items
    }
}
