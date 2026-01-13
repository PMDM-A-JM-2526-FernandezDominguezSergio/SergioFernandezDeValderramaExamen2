package com.example.sergiofernandezdevalderramaexamen2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.sergiofernandezdevalderramaexamen2.databinding.DetalleProductoBinding
import com.example.sergiofernandezdevalderramaexamen2.model.Productos
import com.example.sergiofernandezdevalderramaexamen2.viewmodel.ProductosViewModel

class DetalleProducto : AppCompatActivity() {
    private lateinit var binding: DetalleProductoBinding

    private val viewModel: ProductosViewModel by viewModels()

    private var productoActual: Productos? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DetalleProductoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        recuperarYMostrarDatos()

        binding.eliminar.setOnClickListener {
            productoActual?.let { productoParaBorrar ->
                viewModel.eliminarProducto(productoParaBorrar)

                Toast.makeText(this, "Producto '${productoParaBorrar.nombre}' eliminado", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        binding.cambiar.setOnClickListener {
            val localeList = AppCompatDelegate.getApplicationLocales()

            if (localeList.isEmpty || localeList.get(0)?.language == "es") {
                // cambio a ingles
                val appLocale: androidx.core.os.LocaleListCompat =
                    androidx.core.os.LocaleListCompat.forLanguageTags("en")
                AppCompatDelegate.setApplicationLocales(appLocale)
                binding.cambiar.text = "Cambiar a Español"
            } else {
                // cambio a español
                val appLocale: androidx.core.os.LocaleListCompat =
                    androidx.core.os.LocaleListCompat.forLanguageTags("es")
                AppCompatDelegate.setApplicationLocales(appLocale)
                binding.cambiar.text = "Switch to English"
            }
        }


    }

    private fun recuperarYMostrarDatos() {
        val extras = intent.extras
        if (extras != null) {
            val id = extras.getInt("id", -1)
            val nombre = extras.getString("nombre", "")
            val cantidad = extras.getInt("cantidad", 0)
            val fecha = extras.getString("fechaCaducidad", "")

                productoActual = Productos(id, nombre, cantidad, fecha)

                binding.nombreDetalle.text = nombre
                binding.canitdadDetalle.text = "Cantidad: $cantidad"
                binding.fechaDetalle.text = "Caduca el: $fecha"

        }
    }


}
