package com.example.sergiofernandezdevalderramaexamen2.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "productos")
data class Productos(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "nombre")
    val nombre: String,

    @ColumnInfo(name="cantidad")
    val cantidad: Int,

    @ColumnInfo(name="fechaCaducidad")
    val fechaCaducidad: String,

)
