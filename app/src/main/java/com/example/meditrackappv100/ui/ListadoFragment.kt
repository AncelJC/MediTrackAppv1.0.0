package com.example.meditrackappv100.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button
import com.example.meditrackappv100.R
import com.example.meditrackappv100.MainActivity
import com.example.meditrackappv100.data.ControlMedicoDAO
import com.example.meditrackappv100.adapter.ControlMedicoAdapter


class ListadoFragment : Fragment() {

    private lateinit var dao: ControlMedicoDAO
    private lateinit var adapter: ControlMedicoAdapter
    private lateinit var recyclerView: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_listado, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        dao = ControlMedicoDAO(requireContext())

        recyclerView = view.findViewById(R.id.recycler_controles)
        recyclerView.layoutManager = LinearLayoutManager(context)

        adapter = ControlMedicoAdapter(emptyList()) { controlId ->
            val detalleFragment = DetalleFragment().apply {
                arguments = Bundle().apply {
                    putInt("CONTROL_ID", controlId)
                }
            }
            (activity as MainActivity).navegarA(detalleFragment)
        }
        recyclerView.adapter = adapter

        view.findViewById<Button>(R.id.btn_agregar).setOnClickListener {
            (activity as MainActivity).navegarA(RegistroFragment())
        }
    }

    override fun onResume() {
        super.onResume()
        cargarDatos()
    }

    private fun cargarDatos() {
        val listaControles = dao.obtenerTodosLosControles()
        adapter.actualizarLista(listaControles)
    }
}