package com.example.sergiofernandezdevalderramaexamen2.data

import androidx.lifecycle.LiveData // <-- ¡IMPORTANTE!
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.sergiofernandezdevalderramaexamen2.model.Productos

@Dao
interface ProductosDAO {

    @Insert
    suspend fun insert(producto: Productos)

    @Query("SELECT nombre FROM productos WHERE fechaCaducidad < date('now')")
    fun getCaducados(): List<String>

    @Query("SELECT * FROM productos")
    fun getAll(): LiveData<List<Productos>>

    @Delete
    fun delete(producto: Productos)
}
