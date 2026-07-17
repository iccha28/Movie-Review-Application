package com.example.moviereviewapplication



data class Movie(
    val id: String = "",
    val title: String = "",
    val category: String = "",
    val description: String = "",
    val rating: Double = 0.0,
    val imageRes: Int = 0
)
