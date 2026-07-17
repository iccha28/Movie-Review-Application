package com.example.moviereviewapplication

import org.junit.Assert.assertEquals
import org.junit.Test

class MovieModelTest {

    @Test
    fun testMovieDataClass() {
        val movie = Movie(
            id = "m1",
            title = "Avengers",
            category = "Action",
            description = "The Avengers is an action superhero movie where Iron Man, " +
                    "Captain America, Thor, Hulk, Black Widow and Hawkeye join " +
                    "together to save the Earth from Loki.",
            rating = 9.1,
            imageRes = 101
        )

        assertEquals("m1", movie.id)
        assertEquals("Avengers", movie.title)
        assertEquals("Action", movie.category)
        assertEquals("The Avengers is an action superhero movie where" +
                " Iron Man, Captain America, Thor, Hulk, Black Widow and Hawkeye join together to save the Earth from Loki.", movie.description)
        assertEquals(9.1, movie.rating, 0.01)
        assertEquals(101, movie.imageRes)
    }
}
