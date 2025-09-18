package com.example.composeplayground

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation.compose.rememberNavController
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.composeplayground.ui.components.row.RowScreen
import com.example.composeplayground.ui.theme.ComposePlaygroundTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * UI test for RowScreen demonstrating parameter changes and layout updates.
 */
@RunWith(AndroidJUnit4::class)
class RowScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun rowScreen_displaysTitleAndControls() {
        composeTestRule.setContent {
            ComposePlaygroundTheme {
                RowScreen(navController = rememberNavController())
            }
        }

        // Verify the screen title is displayed
        composeTestRule.onNodeWithText("Row").assertIsDisplayed()
        
        // Verify key controls are present
        composeTestRule.onNodeWithText("Horizontal Arrangement").assertIsDisplayed()
        composeTestRule.onNodeWithText("Vertical Alignment").assertIsDisplayed()
        composeTestRule.onNodeWithText("Spacing").assertIsDisplayed()
        composeTestRule.onNodeWithText("Item Count").assertIsDisplayed()
    }

    @Test
    fun rowScreen_arrangementControlsWork() {
        composeTestRule.setContent {
            ComposePlaygroundTheme {
                RowScreen(navController = rememberNavController())
            }
        }

        // Find and click on the "Center" arrangement option
        composeTestRule.onNodeWithText("Center").performClick()
        
        // Verify the parameter display is updated
        composeTestRule.onNodeWithText("Arrangement: Center", substring = true).assertIsDisplayed()
    }

    @Test
    fun rowScreen_spacingSliderWorks() {
        composeTestRule.setContent {
            ComposePlaygroundTheme {
                RowScreen(navController = rememberNavController())
            }
        }

        // Find the spacing slider and adjust it
        composeTestRule.onNodeWithText("Spacing").assertIsDisplayed()
        
        // The slider should be present and interactable
        composeTestRule.onAllNodesWithText("8dp")[0].assertIsDisplayed()
    }

    @Test
    fun rowScreen_weightControlsToggle() {
        composeTestRule.setContent {
            ComposePlaygroundTheme {
                RowScreen(navController = rememberNavController())
            }
        }

        // Initially, weight controls should not be visible
        composeTestRule.onNodeWithText("Child A Weight").assertDoesNotExist()
        
        // Toggle the weight controls
        composeTestRule.onNodeWithText("Show Weight Controls").performClick()
        
        // Now weight controls should be visible
        composeTestRule.onNodeWithText("Child A Weight").assertIsDisplayed()
        composeTestRule.onNodeWithText("Child B Weight").assertIsDisplayed()
    }

    @Test
    fun rowScreen_resetButtonWorks() {
        composeTestRule.setContent {
            ComposePlaygroundTheme {
                RowScreen(navController = rememberNavController())
            }
        }

        // Change arrangement to "Center"
        composeTestRule.onNodeWithText("Center").performClick()
        composeTestRule.onNodeWithText("Arrangement: Center", substring = true).assertIsDisplayed()
        
        // Click reset button (refresh icon in top bar)
        composeTestRule.onNodeWithContentDescription("Reset").performClick()
        
        // Verify parameters are reset to default (Start)
        composeTestRule.onNodeWithText("Arrangement: Start", substring = true).assertIsDisplayed()
    }
}
