package com.example.navigationdrawer

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class ShoeAdapter(private val list: List<Shoe>) :
    RecyclerView.Adapter<ShoeAdapter.ViewHolder>() {

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val img: ImageView = v.findViewById(R.id.imgShoe)
        val title: TextView = v.findViewById(R.id.txtTitle)
        val price: TextView = v.findViewById(R.id.txtPrice)
    }

    override fun onCreateViewHolder(p: ViewGroup, v: Int): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(p.context)
                .inflate(R.layout.item_shoe, p, false)
        )
    }

    override fun onBindViewHolder(h: ViewHolder, pos: Int) {
        val shoe = list[pos]

        h.title.text = "${shoe.brand} ${shoe.name}"
        h.price.text = "₹${shoe.final_price}"

        Glide.with(h.img.context)
            .load(shoe.image)
            .placeholder(R.drawable.shoe_1)
            .into(h.img)

        h.itemView.setOnClickListener {
            CartManager.addToCart(shoe)
            Toast.makeText(h.itemView.context,
                "Added to cart", Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount() = list.size
}
