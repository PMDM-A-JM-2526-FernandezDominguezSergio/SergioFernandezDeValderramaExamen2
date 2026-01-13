package com.example.sergiofernandezdevalderramaexamen2

import android.app.DatePickerDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.example.sergiofernandezdevalderramaexamen2.databinding.FragmentAddProductoBinding
import com.example.sergiofernandezdevalderramaexamen2.model.Productos
import com.example.sergiofernandezdevalderramaexamen2.viewmodel.ProductosViewModel
import java.util.Calendar

class FragmentAddProducto : Fragment() {

    private lateinit var binding: FragmentAddProductoBinding
    private lateinit var viewModel: ProductosViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAddProductoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        viewModel = ViewModelProvider(requireActivity()).get(ProductosViewModel::class.java)

        // Configuración de los listeners de los botones
        setupButtonClickListeners()
    }

    private fun setupButtonClickListeners() {
        binding.buttonGuardar.setOnClickListener {
            val nombre = binding.editTextNombre.text.toString().trim()
            val cantidadStr = binding.editTextCantidad.text.toString().trim()
            val fechaCaducidad = binding.editTextFecha.text.toString().trim()

            if (nombre.isNotEmpty() && cantidadStr.isNotEmpty() && fechaCaducidad.isNotEmpty()) {
                try {

                    val cantidad = cantidadStr.toInt()


                    val producto = Productos(nombre = nombre, cantidad = cantidad, fechaCaducidad = fechaCaducidad)


                    viewModel.agregarProducto(producto)

                    Toast.makeText(requireContext(), "Producto guardado correctamente", Toast.LENGTH_SHORT).show()
                    limpiarCampos()

                } catch (e: NumberFormatException) {
                    Toast.makeText(requireContext(), "La cantidad debe ser un número", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(requireContext(), "Por favor, rellena todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        binding.buttonLimpiar.setOnClickListener {
            limpiarCampos()
        }


        binding.editTextFecha.setOnClickListener {
            mostrarFecha()
        }
    }

    private fun limpiarCampos() {
        binding.editTextNombre.text = null
        binding.editTextCantidad.text = null
        binding.editTextFecha.text = null
    }

    private fun mostrarFecha() {
        val calendario = Calendar.getInstance()
        val anio = calendario.get(Calendar.YEAR)
        val mes = calendario.get(Calendar.MONTH)
        val dia = calendario.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(requireContext(), { _, year, month, dayOfMonth ->
            val fechaSeleccionada = String.format("%02d/%02d/%d", dayOfMonth, month + 1, year)
            binding.editTextFecha.setText(fechaSeleccionada)
        }, anio, mes, dia)

        datePickerDialog.show()
    }
}
