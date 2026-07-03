package com.example.drinksapplication.domain.Model

data class Product (
    val id: Int,
    val name: String,
    val price: Double,
    val description: String,
    val imageRes: Int,
    val category: String = "All Drinks"
)
