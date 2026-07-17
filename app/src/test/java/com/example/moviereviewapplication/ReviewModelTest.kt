package com.example.moviereviewapplication

import org.junit.Assert.assertEquals
import org.junit.Test

class ReviewModelTest {

    @Test
    fun testReviewDataClass() {
        val review = Review(
            id = "r1",
            user = "TestUser",
            movieTitle = "Inception",
            rating = 5,
            reviewText = "Masterpiece"
        )

        assertEquals("r1", review.id)
        assertEquals("TestUser", review.user)
        assertEquals("Inception", review.movieTitle)
        assertEquals(5, review.rating)
        assertEquals("Masterpiece", review.reviewText)
    }
}
