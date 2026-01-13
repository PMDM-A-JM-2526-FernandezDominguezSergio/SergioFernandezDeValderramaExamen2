package com.example.sergiofernandezdevalderramaexamen2.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.sergiofernandezdevalderramaexamen2.R
import com.example.sergiofernandezdevalderramaexamen2.model.Productos

class ProductosAdapter(
    private var listaProductos: List<Productos>,
    private val onItemClick: (Productos) -> Unit
) : RecyclerView.Adapter<ProductosAdapter.ProductosViewHolder>() {


    class ProductosViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nombre: TextView = itemView.findViewById(R.id.nombre)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductosViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ProductosViewHolder(layoutInflater.inflate(R.layout.item_producto, parent, false))
    }

    override fun onBindViewHolder(holder: ProductosViewHolder, position: Int) {
        val item = listaProductos[position]
        val context = holder.itemView.context

        holder.nombre.text = item.nombre


        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int = listaProductos.size

    fun actualizarLista(nuevaLista: List<Productos>) {
        this.listaProductos = nuevaLista
        notifyDataSetChanged()
    }

}