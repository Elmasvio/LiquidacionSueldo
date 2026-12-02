package com.example.liquidacionsueldo

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class CalculadoraLiquidacionTest {

    private val calculadora = CalculadoraLiquidacion()

    @Test
    fun calcular_casoPrueba500MilCon3Anios_retorna418Mil() {
        val (sueldoBruto, afp, salud, totalDescuentos, bonificacion, sueldoLiquido) =
            calculadora.calcular(sueldoBruto = 500_000.0, aniosServicio = 3)

        assertEquals(500_000.0, sueldoBruto, 0.01)
        assertEquals(50_000.0, afp, 0.01)
        assertEquals(35_000.0, salud, 0.01)
        assertEquals(85_000.0, totalDescuentos, 0.01)
        assertEquals(3_000.0, bonificacion, 0.01)
        assertEquals(418_000.0, sueldoLiquido, 0.01)
    }

    @Test
    fun calcular_casoPrueba800MilCon0Anios_retorna664Mil() {
        val (sueldoBruto, afp, salud, totalDescuentos, bonificacion, sueldoLiquido) =
            calculadora.calcular(sueldoBruto = 800_000.0, aniosServicio = 0)

        assertEquals(800_000.0, sueldoBruto, 0.01)
        assertEquals(80_000.0, afp, 0.01)
        assertEquals(56_000.0, salud, 0.01)
        assertEquals(136_000.0, totalDescuentos, 0.01)
        assertEquals(0.0, bonificacion, 0.01)
        assertEquals(664_000.0, sueldoLiquido, 0.01)
    }

    @Test
    fun calcular_casoPrueba1MillonCon10Anios_retorna840Mil() {
        val (sueldoBruto, afp, salud, totalDescuentos, bonificacion, sueldoLiquido) =
            calculadora.calcular(sueldoBruto = 1_000_000.0, aniosServicio = 10)

        assertEquals(1_000_000.0, sueldoBruto, 0.01)
        assertEquals(100_000.0, afp, 0.01)
        assertEquals(70_000.0, salud, 0.01)
        assertEquals(170_000.0, totalDescuentos, 0.01)
        assertEquals(10_000.0, bonificacion, 0.01)
        assertEquals(840_000.0, sueldoLiquido, 0.01)
    }

    @Test
    fun calcular_sueldoCeroONegativo_lanzaExcepcion() {
        assertThrows(IllegalArgumentException::class.java) {
            calculadora.calcular(sueldoBruto = 0.0, aniosServicio = 2)
        }
        assertThrows(IllegalArgumentException::class.java) {
            calculadora.calcular(sueldoBruto = -100_000.0, aniosServicio = 2)
        }
    }

    @Test
    fun calcular_aniosNegativos_lanzaExcepcion() {
        assertThrows(IllegalArgumentException::class.java) {
            calculadora.calcular(sueldoBruto = 500_000.0, aniosServicio = -1)
        }
    }
}
