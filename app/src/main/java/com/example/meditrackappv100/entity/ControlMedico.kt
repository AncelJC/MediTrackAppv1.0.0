package com.example.meditrackappv100.entity

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class ControlMedico(
    val id: Int = 0,
    val nombres: String,
    val edad: Int,
    val peso: Double,
    val altura: Double,
    val presionArterial: String,
    val comentario: String,
    val imc: Double,
    val fechaHora: String
) {

    companion object {
        private val DATE_TIME_FORMAT = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())

        fun obtenerFechaHoraActual(): String {
            return DATE_TIME_FORMAT.format(Date())
        }


        fun calcularIMC(peso: Double, altura: Double): Double {
            if (altura <= 0) return 0.0
            // Usamos String.format para redondear a 2 decimales.
            return String.format(Locale.US, "%.2f", peso / (altura * altura)).toDouble()
        }

        fun clasificarIMC(imc: Double): String {
            return when {
                imc < 18.5 -> "Bajo peso"
                imc <= 24.9 -> "Peso normal"
                imc <= 29.9 -> "Sobrepeso"
                else -> "Obesidad"
            }
        }
    }
}