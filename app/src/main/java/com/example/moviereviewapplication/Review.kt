package com.example.moviereviewapplication

data class Review(
    val id: String = "",
    val user: String = "",
    val movieTitle: String = "",
    val rating: Int = 0,
    val reviewText: String = ""
)