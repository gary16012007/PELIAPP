package com.gdcj.peliapp.data.repository

import com.gdcj.peliapp.data.local.dao.CategoriaDao
import com.gdcj.peliapp.data.local.dao.PeliculaDao
import com.gdcj.peliapp.data.local.entity.CategoriaEntity
import com.gdcj.peliapp.data.local.entity.PeliculaEntity
import kotlinx.coroutines.flow.Flow

class PeliculaRepository(
    private val peliculaDao: PeliculaDao,
    private val categoriaDao: CategoriaDao
) {
    // --- LÓGICA DE PELÍCULAS ---
    val todasLasPeliculas: Flow<List<PeliculaEntity>> = peliculaDao.obtenerPeliculas()

    suspend fun insertarPelicula(pelicula: PeliculaEntity) {
        peliculaDao.insertar(pelicula)
    }

    suspend fun eliminarPelicula(pelicula: PeliculaEntity) {
        peliculaDao.eliminar(pelicula)
    }

    fun obtenerPeliculasPorCategoria(id: Int): Flow<List<PeliculaEntity>> {
        return peliculaDao.obtenerPeliculasPorCategoria(id)
    }

    // --- LÓGICA DE CATEGORÍAS ---
    val todasLasCategorias: Flow<List<CategoriaEntity>> = categoriaDao.obtenerCategorias()

    suspend fun insertarCategoria(categoria: CategoriaEntity) {
        categoriaDao.insertarCategoria(categoria)
    }

    suspend fun eliminarCategoria(categoria: CategoriaEntity) {
        categoriaDao.eliminarCategoria(categoria)
    }
}