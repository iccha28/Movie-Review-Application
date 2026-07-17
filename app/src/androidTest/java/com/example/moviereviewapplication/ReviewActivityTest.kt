package com.example.moviereviewapplication

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import org.junit.Rule
import org.junit.Test

class ReviewActivityTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testReviewSubmissionFlow() {
        // Start the ReviewScreen
        composeTestRule.setContent {
            ReviewScreen(movieTitle = "Test Movie")
        }

        // Check if the movie title is displayed
        composeTestRule.onNodeWithText("Test Movie").assertExists()

        // Initially, the submit button should be disabled (rating is 0 and review is empty)
        composeTestRule.onNodeWithText("Submit Review").assertIsNotEnabled()

        // Set a rating (click on the 4th star)
        // All stars are "☆" initially.
        composeTestRule.onAllNodesWithText("☆")[3].performClick()

        // Enter review text
        composeTestRule.onNodeWithText("Your review").performTextInput("Great movie!")

        // Now the submit button should be enabled
        composeTestRule.onNodeWithText("Submit Review").assertIsEnabled()

        // Click submit
        composeTestRule.onNodeWithText("Submit Review").performClick()
    }
}
