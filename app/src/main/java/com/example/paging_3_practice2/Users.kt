package com.example.paging_3_practice2

data class Users(
    val info : Info,
    val results: List<Results>
)

data class Info(
    val count : Int,
    val pages : Int,
    val next : String,
    val prev : String
)

data class Results(
    val name : String,
    val gender : String,
    val status : String
)

