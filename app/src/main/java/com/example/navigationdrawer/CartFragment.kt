package com.example.navigationdrawer

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartFragment : Fragment(R.layout.fragment_cart) {

    private lateinit var recyclerView: RecyclerView
    private lateinit var txtTotal: TextView
    private lateinit var txtEmptyCart: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerViewCart)
        txtTotal = view.findViewById(R.id.txtTotal)
        txtEmptyCart = view.findViewById(R.id.txtEmptyCart)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        updateCart()
    }

    private fun updateCart() {

        val cartItems = CartManager.getCartItems()

        recyclerView.adapter = CartAdapter(cartItems) {
            updateCart()
        }

        txtTotal.text = "Total: ₹${CartManager.getTotalPrice()}"

        // Show empty cart message
        if (cartItems.isEmpty()) {
            txtEmptyCart.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            txtEmptyCart.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
        }
    }
}
