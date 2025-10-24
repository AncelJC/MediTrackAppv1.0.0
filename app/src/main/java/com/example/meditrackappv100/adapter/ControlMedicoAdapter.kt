package com.example.meditrackappv100.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.meditrackappv100.R
import com.example.meditrackappv100.entity.ControlMedico
import java.util.Locale

class ControlMedicoAdapter(
    private var controles: List<ControlMedico>,
    private val clickListener: (Int) -> Unit
) : RecyclerView.Adapter<ControlMedicoAdapter.ControlViewHolder>() {

    class ControlViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvFechaHora: TextView = itemView.findViewById(R.id.tv_fecha_hora)
        val tvPacienteNombre: TextView = itemView.findViewById(R.id.tv_paciente_nombre)
        val tvEdad: TextView = itemView.findViewById(R.id.tv_edad)
        val tvAltura: TextView = itemView.findViewById(R.id.tv_altura)
        val tvPresion: TextView = itemView.findViewById(R.id.tv_presion)
        val tvComentariosResumen: TextView = itemView.findViewById(R.id.tv_comentarios_resumen)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ControlViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_control_medico, parent, false)
        return ControlViewHolder(view)
    }

    override fun onBindViewHolder(holder: ControlViewHolder, position: Int) {
        val control = controles[position]

        // 1. Fecha y Hora
        val fecha = control.fechaHora.substringBefore(" ")
        val hora = control.fechaHora.substringAfter(" ")
        holder.tvFechaHora.text = "Fecha Registro: $fecha\nHora Registro: $hora"

        // 2. Paciente
        holder.tvPacienteNombre.text = "Paciente:\n${control.nombres}"

        // 3. Edad y Altura
        holder.tvEdad.text = "Edad:\n${control.edad}"
        val alturaFormateada = String.format(Locale.US, "%.2f", control.altura)
        holder.tvAltura.text = "Altura:\n${alturaFormateada} m"

        // 4. Presión Arterial
        holder.tvPresion.text = "Presión Arterial: ${control.presionArterial} mm Hg"

        // 5. Comentarios: Mostrar resumen
        val resumen = if (control.comentario.length > 40) {
            "${control.comentario.substring(0, 40)}..."
        } else {
            control.comentario
        }
        holder.tvComentariosResumen.text = "Comentarios: $resumen"


        // 6. Listener de Clic
        holder.itemView.setOnClickListener {
            clickListener(control.id)
        }
    }

    override fun getItemCount(): Int = controles.size

    fun actualizarLista(nuevaLista: List<ControlMedico>) {
        controles = nuevaLista
        notifyDataSetChanged()
    }
}