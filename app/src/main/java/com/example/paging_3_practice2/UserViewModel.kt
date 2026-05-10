package com.example.paging_3_practice2

import androidx.lifecycle.ViewModel
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow

class UserViewModel : ViewModel() {

    private val repository = UserRepository()

    val characters: Flow<PagingData<Results>> = repository.getCharacters()
}