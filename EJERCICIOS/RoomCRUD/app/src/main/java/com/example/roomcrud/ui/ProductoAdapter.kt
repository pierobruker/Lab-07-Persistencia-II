package com.example.roomcrud.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.roomcrud.entity.Producto
import com.example.roomcrud.databinding.ItemProductoBinding

class ProductoAdapter(
    private var productos: List<Producto>,
    private val onItemClick: (Producto) -> Unit,
    private val onItemLongClick: (Producto) -> Unit = {}
) : RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder>() {

    inner class ProductoViewHolder(private val binding: ItemProductoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(producto: Producto) {
            binding.tvId.text = "ID: ${producto.id}"
            binding.tvNombre.text = producto.nombre
            binding.tvDescripcion.text = producto.descripcion
            binding.tvPrecio.text = "💰 S/ ${String.format("%.2f", producto.precio)}"
            binding.tvStock.text = "📦 Stock: ${producto.stock}"

            binding.root.setOnClickListener {
                onItemClick(producto)
            }

            binding.root.setOnLongClickListener {
                onItemLongClick(producto)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val binding = ItemProductoBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProductoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        holder.bind(productos[position])
    }

    override fun getItemCount(): Int = productos.size

    fun actualizarLista(nuevosProductos: List<Producto>) {
        productos = nuevosProductos
        notifyDataSetChanged()
    }
}