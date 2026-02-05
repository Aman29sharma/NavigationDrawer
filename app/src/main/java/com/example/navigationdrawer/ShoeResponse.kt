package com.example.navigationdrawer

data class ShoeResponse(
    val status: String,
    val total_products: Int,
    val shoes: List<Shoe>
)
