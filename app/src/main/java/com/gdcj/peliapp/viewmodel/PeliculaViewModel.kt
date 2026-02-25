package com.gdcj.peliapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gdcj.peliapp.data.local.AppDatabase
import com.gdcj.peliapp.data.local.entity.PeliculaEntity
import com.gdcj.peliapp.data.repository.PeliculaRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class PeliculaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PeliculaRepository

    // Estado para saber qué categoría estamos filtrando (null = todas)
    private val _categoriaSeleccionada = MutableStateFlow<Int?>(null)

    init {
        val db = AppDatabase.getDatabase(application)
        repository = PeliculaRepository(db.peliculaDao(), db.categoriaDao())
    }

    // Usamos flatMapLatest para que, si cambia la categoría, el flujo de películas cambie automáticamente
    val listaPeliculas = _categoriaSeleccionada.flatMapLatest { id ->
        if (id == null) repository.todasLasPeliculas
        else repository.obtenerPeliculasPorCategoria(id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun seleccionarCategoria(id: Int?) {
        _categoriaSeleccionada.value = id
    }

    fun insertar(nombre: String, duracion: String, director: String, categoriaId: Int) {
        viewModelScope.launch {
            repository.insertarPelicula(
                PeliculaEntity(
                    nombre = nombre,
                    duracion = duracion,
                    director = director,
                    categoriaId = categoriaId
                )
            )
        }
    }

    fun eliminar(pelicula: PeliculaEntity) {
        viewModelScope.launch {
            repository.eliminarPelicula(pelicula)
        }
    }
}