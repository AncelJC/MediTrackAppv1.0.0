package com.example.meditrackappv100.ui

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.meditrackappv100.R
import com.example.meditrackappv100.MainActivity
import com.example.meditrackappv100.data.ControlMedicoDAO
import com.example.meditrackappv100.entity.ControlMedico

class RegistroFragment : Fragment() {

    private lateinit var dao: ControlMedicoDAO

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_registro, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        dao = ControlMedicoDAO(requireContext())

        view.findViewById<Button>(R.id.btn_registrar).setOnClickListener {
            registrarControl(view)
        }
    }

    private fun registrarControl(view: View) {
        val nombres = view.findViewById<EditText>(R.id.et_nombres).text.toString().trim()
        val edadStr = view.findViewById<EditText>(R.id.et_edad).text.toString()
        val pesoStr = view.findViewById<EditText>(R.id.et_peso).text.toString()
        val alturaStr = view.findViewById<EditText>(R.id.et_altura).text.toString()
        val presion = view.findViewById<EditText>(R.id.et_presion).text.toString().trim()
        val comentario = view.findViewById<EditText>(R.id.et_comentario).text.toString().trim()

        if (nombres.isEmpty() || pesoStr.isEmpty() || alturaStr.isEmpty() || edadStr.isEmpty()) {
            Toast.makeText(context, "Por favor, completa los campos obligatorios.", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val peso = pesoStr.toDouble()
            val altura = alturaStr.toDouble()
            val edad = edadStr.toInt()

            val imc = ControlMedico.calcularIMC(peso, altura)
            val fechaHora = ControlMedico.obtenerFechaHoraActual()

            val nuevoControl = ControlMedico(
                nombres = nombres, edad = edad, peso = peso, altura = altura,
                presionArterial = presion, comentario = comentario,
                imc = imc, fechaHora = fechaHora
            )

            val id = dao.insertarControl(nuevoControl)

            if (id != -1L) {
                mostrarDialogoConfirmacion()
            } else {
                Toast.makeText(context, "Error al guardar el registro.", Toast.LENGTH_LONG).show()
            }
        } catch (e: NumberFormatException) {
            Toast.makeText(context, "Asegúrate de que Peso, Altura y Edad sean números válidos.", Toast.LENGTH_LONG).show()
        }
    }

    private fun mostrarDialogoConfirmacion() {
        AlertDialog.Builder(requireContext())
            .setTitle("Control Médico")
            .setMessage("Su registro de control médico se realizó correctamente.")
            .setPositiveButton("Entendido") { dialog, _ ->
                dialog.dismiss()
                (activity as MainActivity).supportFragmentManager.popBackStack() // Regresa al listado
            }
            .setCancelable(false)
            .show()
    }
}