package com.example.sergiofernandezdevalderramaexamen2

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

import androidx.lifecycle.ViewModelProvider
import kotlin.text.replace

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.sergiofernandezdevalderramaexamen2.adapter.ProductosAdapter
import com.example.sergiofernandezdevalderramaexamen2.model.Productos
import com.example.sergiofernandezdevalderramaexamen2.viewmodel.ProductosViewModel

class FragmentProductos : Fragment() {

    private lateinit var viewModel: ProductosViewModel
    private lateinit var productosAdapter: ProductosAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val vista = inflater.inflate(R.layout.fragment_productos, container, false)
        viewModel = ViewModelProvider(requireActivity()).get(ProductosViewModel::class.java)

        val recyclerView = vista.findViewById<RecyclerView>(R.id.recyclerViewEspectaculos) // Revisa este ID
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        productosAdapter = ProductosAdapter(emptyList()) { producto ->
            detalleProducto(producto)
        }
        recyclerView.adapter = productosAdapter

        return vista
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Aquí ocurre la magia: el fragment se suscribe a los cambios de la base de datos
        viewModel.todosLosProductos.observe(viewLifecycleOwner) { listaDeProductos ->
            // Cuando 'todosLosProductos' notifica un cambio, se ejecuta este código
            productosAdapter.actualizarLista(listaDeProductos)
        }
    }

    private fun detalleProducto(producto: Productos) {

       val intent = Intent(requireContext(), DetalleProducto::class.java)
        intent.putExtra("nombre", producto.nombre)
        intent.putExtra("cantidad", producto.cantidad)
        intent.putExtra("fechaCaducidad", producto.fechaCaducidad)
        startActivity(intent)

    }
}
