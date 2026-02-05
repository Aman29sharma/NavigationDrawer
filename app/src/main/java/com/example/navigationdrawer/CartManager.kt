package com.example.navigationdrawer

object CartManager {

    private val items = mutableListOf<Shoe>()

    fun addToCart(shoe: Shoe) {
        if (items.none { it.id == shoe.id }) items.add(shoe)
    }

    fun removeFromCart(shoe: Shoe) {
        items.removeAll { it.id == shoe.id }
    }

    fun getCartItems(): List<Shoe> = items

    fun getTotalPrice(): Int =
        items.sumOf { it.final_price }
}
