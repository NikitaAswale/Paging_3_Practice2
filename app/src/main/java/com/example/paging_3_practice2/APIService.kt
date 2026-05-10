package com.example.paging_3_practice2

import retrofit2.http.GET
import retrofit2.http.Query

interface APIService {

    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int
    ): Users
}