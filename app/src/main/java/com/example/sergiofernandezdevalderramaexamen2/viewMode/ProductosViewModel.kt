package com.example.sergiofernandezdevalderramaexamen2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.sergiofernandezdevalderramaexamen2.data.ProductosDatabase
import com.example.sergiofernandezdevalderramaexamen2.model.Productos
import com.example.sergiofernandezdevalderramaexamen2.repository.ProductosRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ProductosViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ProductosRepository
    val todosLosProductos: LiveData<List<Productos>>

    init {
        val productosDao = ProductosDatabase.getDatabase(application).productosDao()
        repository = ProductosRepository(productosDao)
        todosLosProductos = repository.todosLosProductos
    }

    fun agregarProducto(producto: Productos) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insert(producto)
        }
    }

    fun eliminarProducto(producto: Productos) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.delete(producto)
        }
    }
}
