package com.example.roomcrud.repository

import com.example.roomcrud.data.ProductoDao
import com.example.roomcrud.entity.Producto
import kotlinx.coroutines.flow.Flow

class ProductoRepository(private val productoDao: ProductoDao) {
    val allProductos: Flow<List<Producto>> = productoDao.getAll()
    val totalProducts: Flow<Int> = productoDao.countProducts()

    suspend fun insert(producto: Producto) = productoDao.insert(producto)
    suspend fun update(producto: Producto) = productoDao.update(producto)
    suspend fun delete(producto: Producto) = productoDao.delete(producto)

    fun search(query: String): Flow<List<Producto>> = productoDao.searchByName(query)
}