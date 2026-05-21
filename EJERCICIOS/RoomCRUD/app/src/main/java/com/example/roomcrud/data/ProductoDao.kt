package com.example.roomcrud.data


import androidx.room.*
import com.example.roomcrud.entity.Producto
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductoDao {
    @Query("SELECT * FROM productos ORDER BY id DESC")
    fun getAll(): Flow<List<Producto>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(producto: Producto)

    @Update
    suspend fun update(producto: Producto)

    @Delete
    suspend fun delete(producto: Producto)

    @Query("SELECT * FROM productos WHERE nombre LIKE '%' || :search || '%'")
    fun searchByName(search: String): Flow<List<Producto>>

    @Query("SELECT COUNT(*) FROM productos")
    fun countProducts(): Flow<Int>
}