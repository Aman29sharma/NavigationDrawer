package com.example.navigationdrawer

data class Shoe(
    val id: Int,
    val brand: String,
    val name: String,
    val price: Int,
    val discount: Int,
    val final_price: Int,
    val category: String,
    val color: String,
    val image: String,
    val rating: Double,
    val sizes: List<Int>,
    val in_stock: Boolean
)
