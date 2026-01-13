package com.example.sergiofernandezdevalderramaexamen2.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.sergiofernandezdevalderramaexamen2.model.Productos


@Database (entities = [Productos::class], version = 1, exportSchema = false)
abstract class ProductosDatabase: RoomDatabase() {

    abstract  fun productosDao(): ProductosDAO

    companion object {

        @Volatile
        private var INSTANCE: ProductosDatabase? = null


        fun getDatabase(context: Context): ProductosDatabase {
            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ProductosDatabase::class.java,
                    "productos_database"
                )
                    .allowMainThreadQueries()
                    .build()

                INSTANCE = instance

                instance
            }
        }
    }
}