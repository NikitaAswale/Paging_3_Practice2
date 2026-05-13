package com.example.paging_3_practice2

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.jvm.java

object RetrofitObject {

    private const val BASE_URL = "https://rickandmortyapi.com/api/"

    val retrofit: APIService = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(APIService::class.java)


}