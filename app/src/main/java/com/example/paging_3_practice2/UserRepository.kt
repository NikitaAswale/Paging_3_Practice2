package com.example.paging_3_practice2

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

class UserRepository {

    private val apiService = RetrofitObject.retrofit

    fun getCharacters(): Flow<PagingData<Results>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                UserPagingSource(apiService)
            }
        ).flow
    }
}