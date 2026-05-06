package com.example.noutaylanefzaoui

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.noutaylanefzaoui.navigation.QuizNavigation
import com.example.noutaylanefzaoui.ui.theme.NoutaylaNefzaouiTheme
import com.example.noutaylanefzaoui.viewmodel.QuizViewModel
import org.junit.Rule
import org.junit.Test

class NavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testNavigationToCategorySelection() {
        composeTestRule.setContent {
            NoutaylaNefzaouiTheme {
                val quizViewModel = QuizViewModel()
                QuizNavigation(quizViewModel)
            }
        }

        // Verify we are on Main Menu
        composeTestRule.onNodeWithText("Tunisian Heritage Quiz").assertExists()

        // Click Start
        composeTestRule.onNodeWithText("START QUIZ").performClick()

        // Verify we are on Category Selection
        composeTestRule.onNodeWithText("Select Category").assertExists()
    }

    @Test
    fun testSettingsInteraction() {
        composeTestRule.setContent {
            NoutaylaNefzaouiTheme {
                val quizViewModel = QuizViewModel()
                QuizNavigation(quizViewModel)
            }
        }

        // Find settings button by content description
        composeTestRule.onNodeWithContentDescription("Settings").assertExists()
        composeTestRule.onNodeWithContentDescription("Settings").performClick()
        
        // Verify settings dialog is shown
        composeTestRule.onNodeWithText("Settings").assertExists()
    }
}
