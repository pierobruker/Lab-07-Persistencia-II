package com.example.roomcrud.viewmodel

import androidx.lifecycle.*
import com.example.roomcrud.entity.Producto
import com.example.roomcrud.repository.ProductoRepository
import kotlinx.coroutines.launch

class ProductoViewModel(private val repository: ProductoRepository) : ViewModel() {

    val allProductos: LiveData<List<Producto>> = repository.allProductos.asLiveData()
    val totalProductos: LiveData<Int> = repository.totalProducts.asLiveData()

    fun insert(producto: Producto) = viewModelScope.launch {
        repository.insert(producto)
    }

    fun update(producto: Producto) = viewModelScope.launch {
        repository.update(producto)
    }

    fun delete(producto: Producto) = viewModelScope.launch {
        repository.delete(producto)
    }

    fun search(query: String): LiveData<List<Producto>> = repository.search(query).asLiveData()
}

class ProductoViewModelFactory(private val repository: ProductoRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProductoViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}