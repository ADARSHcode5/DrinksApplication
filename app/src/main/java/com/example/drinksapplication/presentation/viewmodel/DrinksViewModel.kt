package com.example.drinksapplication.presentation.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.drinksapplication.R
import com.example.drinksapplication.domain.Model.Product

class DrinksViewModel : ViewModel() {
    val allProducts = listOf(
        Product(1, "Whiskey", 499.0, "Aged spirit with bold, smoky flavor.", R.drawable.d1, "Alcoholic"),
        Product(2, "Beer", 199.0, "Refreshing malt beverage, perfect for casual sipping.", R.drawable.d12, "Alcoholic"),
        Product(3, "Red Wine", 799.0, "Rich, fruity wine crafted from red grapes.", R.drawable.d3, "Alcoholic"),
        Product(4, "Mineral Water", 20.0, "Pure hydration with natural minerals.", R.drawable.d4, "Non-Alcoholic"),
        Product(5, "Green Tea", 99.0, "Light, soothing tea packed with antioxidants.", R.drawable.d5, "Non-Alcoholic"),
        Product(6, "Coffee", 149.0, "Strong, aromatic brew to energize your day.", R.drawable.d13, "Non-Alcoholic"),
        Product(7, "Orange Juice", 80.0, "Citrusy and refreshing, full of vitamin C.", R.drawable.d7, "Juices"),
        Product(8, "Apple Juice", 90.0, "Sweet and crisp juice made from fresh apples.", R.drawable.d14, "Juices"),
        Product(9, "Pomegranate Juice", 120.0, "Tangy, antioxidant-rich juice for a healthy boost.", R.drawable.d8, "Juices"),
        Product(10, "Cola", 40.0, "Classic fizzy drink with caramel flavor.", R.drawable.d9, "Soft Drinks"),
        Product(11, "Lemon Soda", 35.0, "Zesty, sparkling soda with a citrus twist.", R.drawable.d10, "Soft Drinks"),
        Product(12, "Tonic Water", 50.0, "Bitter-sweet carbonated mixer with quinine.", R.drawable.d11, "Soft Drinks")
    )

    var favorites = mutableStateOf(setOf<Int>())
        private set

    var cartItems = mutableStateOf(mapOf<Int, Int>()) // ProductId to Quantity
        private set

    var searchQuery = mutableStateOf("")
        private set

    fun onSearchQueryChange(newQuery: String) {
        searchQuery.value = newQuery
    }

    fun toggleFavorite(productId: Int) {
        val current = favorites.value
        favorites.value = if (current.contains(productId)) current - productId else current + productId
    }

    fun addToCart(productId: Int) {
        val current = cartItems.value
        val count = current.getOrDefault(productId, 0)
        cartItems.value = current + (productId to (count + 1))
    }

    fun removeFromCart(productId: Int) {
        val current = cartItems.value
        val count = current.getOrDefault(productId, 0)
        if (count > 1) {
            cartItems.value = current + (productId to (count - 1))
        } else {
            cartItems.value = current - productId
        }
    }
}
