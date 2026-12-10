package org.insbaixcamp.fitnessapp

import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextReplacement
import org.insbaixcamp.fitnessapp.ui.screen.WeightTrackingScreen
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class WeightTrackingIntegrationTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Before
    fun mostrarSeguiment() {
        composeRule.setContent {
            FitnessAppTheme {
                WeightTrackingScreen(70.0, 60.0, 170)
            }
        }
    }

    @Test
    fun guardarPes_actualitzaIMC() {
        composeRule.onNode(hasSetTextAction())
            .performTextReplacement("80")
        composeRule.onNodeWithText("Guardar pes")
            .performClick()
        composeRule.onNodeWithText("27.68")
            .assertIsDisplayed()
    }

    @Test
    fun controlsRegistrePes_exposenEtiquetesIAccions() {
        composeRule.onNode(hasSetTextAction() and hasText("Nou pes kg"))
            .assertIsDisplayed()
            .assertIsEnabled()

        composeRule.onNodeWithText("Guardar pes")
            .assertIsDisplayed()
            .assertIsEnabled()
            .assertHasClickAction()
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Button))
    }
}
