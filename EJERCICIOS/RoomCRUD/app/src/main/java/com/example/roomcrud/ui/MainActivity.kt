package com.example.roomcrud.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.roomcrud.data.AppDatabase
import com.example.roomcrud.entity.Producto
import com.example.roomcrud.repository.ProductoRepository
import com.example.roomcrud.viewmodel.ProductoViewModel
import com.example.roomcrud.viewmodel.ProductoViewModelFactory
import com.example.roomcrud.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ProductoAdapter
    private var productoSeleccionado: Producto? = null

    // Inicialización del ViewModel siguiendo el patrón Repository
    private val viewModel: ProductoViewModel by viewModels {
        ProductoViewModelFactory(ProductoRepository(AppDatabase.getDatabase(this).productoDao()))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupObservers()
        setupListeners()
    }

    private fun setupRecyclerView() {
        // Se inicializa el adapter con una lista vacía y el lambda para el click
        adapter = ProductoAdapter(emptyList(), { producto ->
            productoSeleccionado = producto
            binding.etNombre.setText(producto.nombre)
            binding.etDescripcion.setText(producto.descripcion)
            binding.etPrecio.setText(producto.precio.toString())
            binding.etStock.setText(producto.stock.toString())
            Toast.makeText(this, "Seleccionado: ${producto.nombre}", Toast.LENGTH_SHORT).show()
        })
        binding.rvProductos.layoutManager = LinearLayoutManager(this)
        binding.rvProductos.adapter = adapter
    }

    private fun setupObservers() {
        // Observa la lista completa de productos
        viewModel.allProductos.observe(this) { productos ->
            adapter.actualizarLista(productos)
            // Mostrar/Ocultar RecyclerView si está vacío
            binding.rvProductos.visibility = if (productos.isEmpty()) View.GONE else View.VISIBLE
        }

        // Observa el contador de la base de datos
        viewModel.totalProductos.observe(this) { total ->
            binding.tvContador.text = "Total productos: $total"
        }
    }

    private fun setupListeners() {
        // Botón Crear
        binding.btnCrear.setOnClickListener {
            val p = obtenerProductoDeCampos()
            if (validarCampos(p)) {
                viewModel.insert(p)
                limpiarCampos()
                Toast.makeText(this, "Producto guardado", Toast.LENGTH_SHORT).show()
            }
        }

        // Botón Actualizar
        binding.btnActualizar.setOnClickListener {
            productoSeleccionado?.let {
                val p = obtenerProductoDeCampos().copy(id = it.id)
                if (validarCampos(p)) {
                    viewModel.update(p)
                    limpiarCampos()
                    Toast.makeText(this, "Producto actualizado", Toast.LENGTH_SHORT).show()
                }
            } ?: Toast.makeText(this, "Seleccione un producto de la lista", Toast.LENGTH_SHORT).show()
        }

        // Botón Eliminar
        binding.btnEliminar.setOnClickListener {
            productoSeleccionado?.let {
                viewModel.delete(it)
                limpiarCampos()
                Toast.makeText(this, "Producto eliminado", Toast.LENGTH_SHORT).show()
            } ?: Toast.makeText(this, "Seleccione un producto para eliminar", Toast.LENGTH_SHORT).show()
        }

        // Botón Limpiar
        binding.btnLimpiar.setOnClickListener {
            limpiarCampos()
        }

        // Buscador en tiempo real
        binding.etBusqueda.addTextChangedListener(object : TextWatcher {
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString()
                viewModel.search(query).observe(this@MainActivity) { listaFiltrada ->
                    adapter.actualizarLista(listaFiltrada)
                }
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun obtenerProductoDeCampos(): Producto {
        return Producto(
            nombre = binding.etNombre.text.toString().trim(),
            descripcion = binding.etDescripcion.text.toString().trim(),
            precio = binding.etPrecio.text.toString().toDoubleOrNull() ?: 0.0,
            stock = binding.etStock.text.toString().toIntOrNull() ?: 0
        )
    }

    private fun validarCampos(p: Producto): Boolean {
        if (p.nombre.isEmpty()) {
            Toast.makeText(this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun limpiarCampos() {
        binding.etNombre.text?.clear()
        binding.etDescripcion.text?.clear()
        binding.etPrecio.text?.clear()
        binding.etStock.text?.clear()
        productoSeleccionado = null
        binding.etNombre.requestFocus()
    }
}
