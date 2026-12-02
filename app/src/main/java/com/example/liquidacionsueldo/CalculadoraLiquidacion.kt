package com.example.liquidacionsueldo

/**
 * Privacidad por diseño:
 * Los datos de remuneraciones y antigüedad son datos sensibles del trabajador.
 * No se escriben en Logcat ni se envían por red; los cálculos se realizan localmente en memoria.
 */
data class ResultadoLiquidacion(
    val sueldoBruto: Double,
    val afp: Double,
    val salud: Double,
    val totalDescuentos: Double,
    val bonificacion: Double,
    val sueldoLiquido: Double,
)

class CalculadoraLiquidacion {

    fun calcular(sueldoBruto: Double, aniosServicio: Int): ResultadoLiquidacion {
        require(sueldoBruto > 0.0) { "El sueldo bruto debe ser mayor que 0" }
        require(aniosServicio >= 0) { "Los años de servicio no pueden ser negativos" }

        val afp = sueldoBruto * 0.10
        val salud = sueldoBruto * 0.07
        val totalDescuentos = afp + salud
        val bonificacion = aniosServicio * 1000.0
        val sueldoLiquido = (sueldoBruto - totalDescuentos) + bonificacion

        return ResultadoLiquidacion(
            sueldoBruto = sueldoBruto,
            afp = afp,
            salud = salud,
            totalDescuentos = totalDescuentos,
            bonificacion = bonificacion,
            sueldoLiquido = sueldoLiquido,
        )
    }
}
