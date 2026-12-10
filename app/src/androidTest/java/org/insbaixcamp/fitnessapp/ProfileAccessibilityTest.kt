package org.insbaixcamp.fitnessapp

import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import org.insbaixcamp.fitnessapp.ui.screen.ProfileScreen
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class ProfileAccessibilityTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun editarPerfil_exposaUnBotoAmbNomIAccio() {
        var edicioOberta = false
        composeRule.setContent {
            FitnessAppTheme {
                ProfileScreen(
                    nom = "Laia Soler",
                    email = "laia.soler@example.com",
                    dataNaixement = 946684800000L,
                    genere = "Dona",
                    pes = 60.0,
                    alçada = 170,
                    objectiu = "Guanyar massa muscular",
                    onEditar = { edicioOberta = true }
                )
            }
        }

        composeRule.onNodeWithContentDescription("Editar perfil")
            .assertHasClickAction()
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Button))
            .performClick()
        composeRule.runOnIdle { assertTrue(edicioOberta) }
    }
}
