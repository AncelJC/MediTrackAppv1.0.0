package com.example.meditrackappv100.ui

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.meditrackappv100.R
import com.example.meditrackappv100.MainActivity
import com.example.meditrackappv100.data.ControlMedicoDAO
import com.example.meditrackappv100.entity.ControlMedico
import java.util.Locale

class DetalleFragment : Fragment() {

    private var controlId: Int = 0
    private lateinit var dao: ControlMedicoDAO
    private var controlMedico: ControlMedico? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            controlId = it.getInt("CONTROL_ID", 0)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_detalle, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        dao = ControlMedicoDAO(requireContext())

        if (controlId > 0) {
            cargarDetalle(view)
        } else {
            Toast.makeText(context, "Error: ID de control no válido.", Toast.LENGTH_SHORT).show()
            (activity as MainActivity).supportFragmentManager.popBackStack()
        }

        view.findViewById<Button>(R.id.btn_eliminar_registro).setOnClickListener {
            mostrarDialogoEliminar()
        }
    }

    private fun cargarDetalle(view: View) {
        controlMedico = dao.obtenerControlPorId(controlId)

        controlMedico?.let { control ->

            val fecha = control.fechaHora.substringBefore(" ")
            val hora = control.fechaHora.substringAfter(" ")
            view.findViewById<TextView>(R.id.tv_fecha_hora).text = "Fecha: $fecha\nHora: $hora"

            view.findViewById<TextView>(R.id.tv_paciente).text = control.nombres
            view.findViewById<TextView>(R.id.tv_edad).text = control.edad.toString()

            val alturaFormateada = String.format(Locale.US, "%.2f", control.altura)
            view.findViewById<TextView>(R.id.tv_altura).text = "${alturaFormateada} m"

            view.findViewById<TextView>(R.id.tv_presion_arterial).text = "${control.presionArterial} mm Hg"

            view.findViewById<TextView>(R.id.tv_comentarios).text = control.comentario

            val clasificacion = ControlMedico.clasificarIMC(control.imc)
            view.findViewById<TextView>(R.id.tv_imc_clasificacion).text = clasificacion

        } ?: run {
            Toast.makeText(context, "Registro no encontrado.", Toast.LENGTH_SHORT).show()
            (activity as MainActivity).supportFragmentManager.popBackStack()
        }
    }

    private fun mostrarDialogoEliminar() {
        AlertDialog.Builder(requireContext())
            .setTitle("Eliminar Registro")
            .setMessage("Los datos se eliminarán permanentemente. ¿Deseas continuar?")
            .setPositiveButton("Eliminar") { dialog, _ ->
                eliminarRegistro()
                dialog.dismiss()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun eliminarRegistro() {
        val filasEliminadas = dao.eliminarControl(controlId)
        if (filasEliminadas > 0) {
            Toast.makeText(context, "Registro eliminado con éxito.", Toast.LENGTH_SHORT).show()
            (activity as MainActivity).supportFragmentManager.popBackStack()
        } else {
            Toast.makeText(context, "Error al intentar eliminar el registro.", Toast.LENGTH_SHORT).show()
        }
    }
}