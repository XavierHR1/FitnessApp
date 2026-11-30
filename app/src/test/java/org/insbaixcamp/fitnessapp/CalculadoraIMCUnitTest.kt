package org.insbaixcamp.fitnessapp

import org.insbaixcamp.fitnessapp.utils.CalculadoraIMC
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraIMCUnitTest {

    @Test
    fun testCalcularIMC_ValorsStandard() {
        val pes = 70.0
        val alçada = 170
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(24.22, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_AlçadaBaixa() {
        val pes = 70.0
        val alçada = 100
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(70.0, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_AlçadaAlta() {
        val pes = 70.0
        val alçada = 250
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(11.2, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_PesVariat() {
        // Pes de 60 kg i alçada de 170 cm -> 20.76
        val imc1 = CalculadoraIMC.calcularIMC(60.0, 170)
        assertEquals(20.76, imc1, 0.01)

        // Pes de 85 kg i alçada de 180 cm -> 26.23
        val imc2 = CalculadoraIMC.calcularIMC(85.0, 180)
        assertEquals(26.23, imc2, 0.01)
    }

    @Test
    fun testCalcularIMC_PesZero() {
        val imc = CalculadoraIMC.calcularIMC(0.0, 170)
        assertEquals(0.0, imc, 0.0)
    }

    @Test
    fun testCalcularIMC_AlçadaZeroOInvalida() {
        // Alçada 0 o negativa no ha de provocar divisió per zero (divisió per 0 torna 0.0)
        val imcZero = CalculadoraIMC.calcularIMC(70.0, 0)
        assertEquals(0.0, imcZero, 0.0)

        val imcNegatiu = CalculadoraIMC.calcularIMC(70.0, -170)
        assertEquals(0.0, imcNegatiu, 0.0)
    }

    @Test
    fun testCalcularIMC_PesNegatiu() {
        val imc = CalculadoraIMC.calcularIMC(-70.0, 170)
        assertEquals(0.0, imc, 0.0)
    }

    @Test
    fun calcularIMC_pes70Alcada170_retorna2422() {
        // Arrange
        val pes = 70.0
        val alcada = 170

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(24.22, resultat, 0.1)
    }

    // --- Exercici autònom (Activitat 2) ---

    @Test
    fun calcularIMC_U01_pes72_5Alcada175_retorna2367() {
        // Arrange
        val pes = 72.5
        val alcada = 175
        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        // Assert
        assertEquals(23.67, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_U02_pes65_0Alcada173_retorna2172() {
        // Arrange
        val pes = 65.0
        val alcada = 173
        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        // Assert
        assertEquals(21.72, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_U03_pes1_0Alcada1_retorna10000() {
        // Arrange
        val pes = 1.0
        val alcada = 1
        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        // Assert
        assertEquals(10000.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_U04_pes0_0Alcada0_retorna0() {
        // Arrange
        val pes = 0.0
        val alcada = 0
        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_U05_pesNegatiuValidAlcada180_retorna0() {
        // Arrange
        val pes = -0.01
        val alcada = 180
        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)
        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }

    // --- Nou requisit: valors no finits (Activitat 4) ---

    @Test
    fun calcularIMC_pesNaN_retorna0() {
        val resultat = CalculadoraIMC.calcularIMC(Double.NaN, 170)
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun calcularIMC_pesInfinite_retorna0() {
        val resultat = CalculadoraIMC.calcularIMC(Double.POSITIVE_INFINITY, 170)
        assertEquals(0.0, resultat, 0.000001)
    }
}
