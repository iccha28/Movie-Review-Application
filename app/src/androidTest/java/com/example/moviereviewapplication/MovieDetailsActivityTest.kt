package com.example.moviereviewapplication

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class MovieDetailsActivityTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testMovieDetailsDisplay() {
        val testTitle = "Inception"
        val testRating = "9.0"
        val testCategory = "Sci-Fi"
        val testDescription = "A thief who steals corporate secrets through the use of dream-sharing technology."

        composeTestRule.setContent {
            MovieDetailsScreen(
                movieTitle = testTitle,
                movieRating = testRating,
                movieCategory = testCategory,
                movieDescription = testDescription
            )
        }

        // Verify Title
        composeTestRule.onNodeWithText(testTitle).assertExists()

        // Verify Rating
        composeTestRule.onNodeWithText("⭐ Rating : $testRating").assertExists()

        // Verify Category
        composeTestRule.onNodeWithText("Category : $testCategory").assertExists()

        // Verify Description
        composeTestRule.onNodeWithText(testDescription).assertExists()

        // Verify Buttons
        composeTestRule.onNodeWithText("Watch Trailer").assertExists()
        composeTestRule.onNodeWithText("Write Review").assertExists()
        composeTestRule.onNodeWithText("Next").assertExists()
    }

    @Test
    fun testBackButtonClick() {
        var backClicked = false
        composeTestRule.setContent {
            MovieDetailsScreen(onBackClick = { backClicked = true })
        }

        composeTestRule.onNodeWithText("Next").performClick()
        assert(backClicked)
    }
}
