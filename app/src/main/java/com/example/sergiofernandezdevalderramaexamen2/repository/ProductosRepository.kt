package com.example.sergiofernandezdevalderramaexamen2.repository

import androidx.lifecycle.LiveData
import com.example.sergiofernandezdevalderramaexamen2.data.ProductosDAO
import com.example.sergiofernandezdevalderramaexamen2.model.Productos

class ProductosRepository(private val productosDAO: ProductosDAO) {
    val todosLosProductos: LiveData<List<Productos>> = productosDAO.getAll()

    suspend fun insert(producto: Productos) {
        productosDAO.insert(producto)
    }
    suspend fun delete(producto: Productos) {
        productosDAO.delete(producto)
    }
}
