package com.example.navigationdrawer

import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("shoes_api.json")
    fun getProducts(): Call<ShoeResponse>
}
