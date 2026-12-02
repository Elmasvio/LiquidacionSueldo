package com.example.liquidacionsueldo

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToLong

class MainActivity : AppCompatActivity() {

    private lateinit var etNombreTrabajador: EditText
    private lateinit var etSueldoBruto: EditText
    private lateinit var etAniosServicio: EditText
    private lateinit var btnCalcular: Button
    private lateinit var btnLimpiar: Button

    private lateinit var tvTrabajadorResultado: TextView
    private lateinit var tvSueldoBrutoRes: TextView
    private lateinit var tvBonificacionRes: TextView
    private lateinit var tvDescuentosRes: TextView
    private lateinit var tvSueldoLiquidoRes: TextView

    // Clase separada encargada solo de los cálculos de la liquidación.
    private val calculadora = CalculadoraLiquidacion()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Privacidad por diseño:
        // Los sueldos y nombres son datos sensibles del trabajador.
        // No se imprimen en logs (Logcat), no se guardan en disco ni se envían por internet.
        inicializarVistas()
        configurarBotones()
        limpiarTodo(mostrarAviso = false)
    }

    private fun inicializarVistas() {
        etNombreTrabajador = findViewById(R.id.etNombreTrabajador)
        etSueldoBruto = findViewById(R.id.etSueldoBruto)
        etAniosServicio = findViewById(R.id.etAniosServicio)
        btnCalcular = findViewById(R.id.btnCalcular)
        btnLimpiar = findViewById(R.id.btnLimpiar)

        tvTrabajadorResultado = findViewById(R.id.tvTrabajadorResultado)
        tvSueldoBrutoRes = findViewById(R.id.tvSueldoBrutoRes)
        tvBonificacionRes = findViewById(R.id.tvBonificacionRes)
        tvDescuentosRes = findViewById(R.id.tvDescuentosRes)
        tvSueldoLiquidoRes = findViewById(R.id.tvSueldoLiquidoRes)
    }

    private fun configurarBotones() {
        btnCalcular.setOnClickListener {
            calcular()
        }

        btnLimpiar.setOnClickListener {
            limpiarTodo(mostrarAviso = true)
        }
    }

    private fun calcular() {
        etNombreTrabajador.error = null
        etSueldoBruto.error = null
        etAniosServicio.error = null

        val nombre = etNombreTrabajador.text.toString().trim()
        val sueldoTexto = etSueldoBruto.text.toString().trim()
        val aniosTexto = etAniosServicio.text.toString().trim()

        // 1. Validar que ningún campo esté vacío
        if (nombre.isEmpty()) {
            etNombreTrabajador.error = "Ingrese el nombre del trabajador"
            Toast.makeText(this, "Falta ingresar el nombre", Toast.LENGTH_SHORT).show()
            return
        }
        if (sueldoTexto.isEmpty()) {
            etSueldoBruto.error = "Ingrese el sueldo bruto"
            Toast.makeText(this, "Falta ingresar el sueldo bruto", Toast.LENGTH_SHORT).show()
            return
        }
        if (aniosTexto.isEmpty()) {
            etAniosServicio.error = "Ingrese los años de servicio"
            Toast.makeText(this, "Faltan los años de servicio", Toast.LENGTH_SHORT).show()
            return
        }

        // 2. Validar que los números sean correctos
        val sueldoBruto = sueldoTexto.toDoubleOrNull()
        if ((sueldoBruto == null) || (sueldoBruto <= 0.0)) {
            etSueldoBruto.error = "Debe ser mayor que 0"
            Toast.makeText(this, "El sueldo bruto debe ser mayor que 0", Toast.LENGTH_SHORT).show()
            return
        }

        val aniosServicio = aniosTexto.toIntOrNull()
        if ((aniosServicio == null) || (aniosServicio < 0)) {
            etAniosServicio.error = "Ingrese un número válido"
            Toast.makeText(this, "Los años no pueden ser negativos", Toast.LENGTH_SHORT).show()
            return
        }

        // 3. Calcular usando la clase separada y mostrar resultados
        val (bruto, afp, salud, totalDescuentos, bonificacion, sueldoLiquido) =
            calculadora.calcular(sueldoBruto, aniosServicio)

        tvTrabajadorResultado.text = getString(R.string.res_trabajador, nombre)
        tvSueldoBrutoRes.text = getString(R.string.res_sueldo_bruto, formatearPesos(bruto))
        tvBonificacionRes.text = getString(R.string.res_bonificacion, formatearPesos(bonificacion))
        tvDescuentosRes.text = getString(
            R.string.res_descuentos,
            formatearPesos(afp),
            formatearPesos(salud),
            formatearPesos(totalDescuentos),
        )
        tvSueldoLiquidoRes.text = getString(R.string.res_sueldo_liquido, formatearPesos(sueldoLiquido))
    }

    private fun limpiarTodo(mostrarAviso: Boolean) {
        etNombreTrabajador.text.clear()
        etSueldoBruto.text.clear()
        etAniosServicio.text.clear()

        etNombreTrabajador.error = null
        etSueldoBruto.error = null
        etAniosServicio.error = null

        tvTrabajadorResultado.text = getString(R.string.res_trabajador_vacio)
        tvSueldoBrutoRes.text = getString(R.string.res_sueldo_bruto_vacio)
        tvBonificacionRes.text = getString(R.string.res_bonificacion_vacio)
        tvDescuentosRes.text = getString(R.string.res_descuentos_vacio)
        tvSueldoLiquidoRes.text = getString(R.string.res_sueldo_liquido_vacio)

        if (mostrarAviso) {
            Toast.makeText(this, "Campos y resultados limpiados", Toast.LENGTH_SHORT).show()
        }
    }

    private fun formatearPesos(valor: Double): String {
        val formatoCl = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL")).apply {
            maximumFractionDigits = 0
            minimumFractionDigits = 0
        }
        return formatoCl.format(valor.roundToLong())
    }
}
