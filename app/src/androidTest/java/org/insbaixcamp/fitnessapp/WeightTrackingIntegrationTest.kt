package org.insbaixcamp.fitnessapp

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.insbaixcamp.fitnessapp.ui.screen.WeightTrackingScreen
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme
import org.junit.Rule
import org.junit.Test

class WeightTrackingIntegrationTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun guardarPes_actualitzaIMC() {
        composeRule.setContent {
            FitnessAppTheme {
                WeightTrackingScreen(70.0, 60.0, 170)
            }
        }

        composeRule.onNode(hasSetTextAction())
            .performTextReplacement("80")
        composeRule.onNodeWithText("Guardar pes")
            .performClick()
        composeRule.onNodeWithText("27.68")
            .assertIsDisplayed()
    }
}
