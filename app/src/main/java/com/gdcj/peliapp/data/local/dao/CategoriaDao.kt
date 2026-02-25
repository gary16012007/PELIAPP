package com.gdcj.peliapp.data.local.dao

import androidx.room.*
import com.gdcj.peliapp.data.local.entity.CategoriaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoriaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarCategoria(categoria: CategoriaEntity)

    @Update
    suspend fun actualizarCategoria(categoria: CategoriaEntity)

    @Delete
    suspend fun eliminarCategoria(categoria: CategoriaEntity)

    @Query("SELECT * FROM categorias ORDER BY nombre ASC")
    fun obtenerCategorias(): Flow<List<CategoriaEntity>>

    // 👇 NUEVO (para insertar solo una vez en onCreate)
    @Query("SELECT * FROM categorias")
    suspend fun obtenerCategoriasUnaVez(): List<CategoriaEntity>
}