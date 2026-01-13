package com.example.sergiofernandezdevalderramaexamen2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.sergiofernandezdevalderramaexamen2.databinding.MenuPrincipalBinding

class MenuPrincipal : AppCompatActivity() {

    private lateinit var binding: MenuPrincipalBinding // Puedes usar lateinit para simplificar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = MenuPrincipalBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // --- SOLUCIÓN: Carga el primer fragmento al iniciar la actividad ---
        if (savedInstanceState == null) {
            cambiarFragmento(FragmentProductos())
            // Opcional pero recomendado: marca el ítem del menú como seleccionado
            binding.bottomNavigationView.selectedItemId = R.id.producto
        }

        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.caducados -> {
                    cambiarFragmento(FragmentCaducado())
                    true
                }

                R.id.producto -> {
                    cambiarFragmento(FragmentProductos())
                    true
                }

                R.id.addProducto -> {
                    cambiarFragmento(FragmentAddProducto())
                    true
                }

                else -> false

            }
        }
    }

    private fun cambiarFragmento(fragmento: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainerView2, fragmento)
            .commit()
    }

}
