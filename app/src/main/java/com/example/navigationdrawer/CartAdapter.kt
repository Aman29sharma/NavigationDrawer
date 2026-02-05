package com.example.navigationdrawer

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class CartAdapter(
    private val list: List<Shoe>,
    private val onUpdate: () -> Unit
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgCartShoe)
        val title: TextView = view.findViewById(R.id.txtCartTitle)
        val price: TextView = view.findViewById(R.id.txtCartPrice)
        val remove: TextView = view.findViewById(R.id.txtRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val shoe = list[position]

        holder.title.text = "${shoe.brand} ${shoe.name}"
        holder.price.text = "₹${shoe.final_price}"

        Glide.with(holder.img.context)
            .load(shoe.image)
            .into(holder.img)

        holder.remove.setOnClickListener {
            CartManager.removeFromCart(shoe)
            onUpdate()
        }
    }

    override fun getItemCount() = list.size
}
