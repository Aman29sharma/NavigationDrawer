package com.example.navigationdrawer

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class GalleryFragment : Fragment(R.layout.fragment_gallery) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewShoes)
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)

        RetrofitInstance.api.getProducts()
            .enqueue(object : Callback<ShoeResponse> {

                override fun onResponse(
                    call: Call<ShoeResponse>,
                    response: Response<ShoeResponse>
                ) {
                    if (response.isSuccessful && response.body() != null) {
                        recyclerView.adapter =
                            ShoeAdapter(response.body()!!.shoes)
                    }
                }

                override fun onFailure(call: Call<ShoeResponse>, t: Throwable) {}
            })
    }
}
