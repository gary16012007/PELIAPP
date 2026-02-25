package com.gdcj.peliapp.data.local.dao

import androidx.room.*
import com.gdcj.peliapp.data.local.entity.PeliculaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PeliculaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(pelicula: PeliculaEntity)

    @Update
    suspend fun actualizar(pelicula: PeliculaEntity)

    @Delete
    suspend fun eliminar(pelicula: PeliculaEntity)

    @Query("SELECT * FROM peliculas ORDER BY nombre ASC")
    fun obtenerPeliculas(): Flow<List<PeliculaEntity>>

    @Query("SELECT * FROM peliculas WHERE categoriaId = :categoriaId")
    fun obtenerPeliculasPorCategoria(categoriaId: Int): Flow<List<PeliculaEntity>>
}