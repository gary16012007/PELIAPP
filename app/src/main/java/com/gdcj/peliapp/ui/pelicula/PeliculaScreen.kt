package com.gdcj.peliapp.ui.pelicula

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items // IMPORTANTE
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gdcj.peliapp.data.local.entity.PeliculaEntity
import com.gdcj.peliapp.ui.viewmodel.PeliculaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeliculaScreen(
    categoriaId: Int,
    categoriaNombre: String,
    onBack: () -> Unit,
    viewModel: PeliculaViewModel = viewModel()
) {
    LaunchedEffect(categoriaId) { viewModel.seleccionarCategoria(categoriaId) }

    val listaPeliculas by viewModel.listaPeliculas.collectAsState()
    var nombre by remember { mutableStateOf("") }
    var director by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Películas: $categoriaNombre") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Atrás") }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Título") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = director, onValueChange = { director = it }, label = { Text("Director") }, modifier = Modifier.fillMaxWidth())

            Button(
                onClick = {
                    if (nombre.isNotBlank()) {
                        viewModel.insertar(nombre, "120 min", director, categoriaId)
                        nombre = ""; director = ""
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            ) { Text("Agregar Película") }

            LazyColumn {
                // CORRECCIÓN: Lista directa
                items(listaPeliculas) { pelicula ->
                    PeliculaItem(pelicula = pelicula, onDelete = { viewModel.eliminar(pelicula) })
                }
            }
        }
    }
}

@Composable
fun PeliculaItem(pelicula: PeliculaEntity, onDelete: () -> Unit) {
    ListItem(
        headlineContent = { Text(pelicula.nombre) },
        supportingContent = { Text("${pelicula.director} • ${pelicula.duracion}") },
        trailingContent = {
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, tint = MaterialTheme.colorScheme.error, contentDescription = null)
            }
        }
    )
}