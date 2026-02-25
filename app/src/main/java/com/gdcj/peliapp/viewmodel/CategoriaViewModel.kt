package com.gdcj.peliapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gdcj.peliapp.data.local.AppDatabase
import com.gdcj.peliapp.data.local.entity.CategoriaEntity
import com.gdcj.peliapp.data.repository.PeliculaRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CategoriaViewModel(application: Application) : AndroidViewModel(application) {

    // 1. Instanciamos el repositorio (En una app más grande usaríamos Hilt aquí)
    private val repository: PeliculaRepository

    init {
        val db = AppDatabase.getDatabase(application)
        repository = PeliculaRepository(db.peliculaDao(), db.categoriaDao())
    }

    // 2. Exponemos la lista como un StateFlow
    val listaCategorias = repository.todasLasCategorias
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // 3. Operaciones CRUD
    fun insertar(nombre: String) {
        if (nombre.isBlank()) return // Validación simple
        viewModelScope.launch {
            repository.insertarCategoria(CategoriaEntity(nombre = nombre))
        }
    }

    fun eliminar(categoria: CategoriaEntity) {
        viewModelScope.launch {
            repository.eliminarCategoria(categoria)
        }
    }

    // Podrías añadir actualizar si lo necesitas
}