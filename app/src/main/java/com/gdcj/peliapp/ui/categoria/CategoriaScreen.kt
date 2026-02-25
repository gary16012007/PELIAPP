package com.gdcj.peliapp.ui.categoria

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gdcj.peliapp.data.local.entity.CategoriaEntity
import com.gdcj.peliapp.ui.viewmodel.CategoriaViewModel

// IMPORTANTE: Esta ruta debe coincidir con tu estructura de carpetas

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriaScreen(
    // Corregimos la inicialización para evitar errores de inferencia de tipo
    viewModel: CategoriaViewModel = viewModel(),
    onCategoriaClick: (Int, String) -> Unit
) {
    // Necesitas: import androidx.compose.runtime.collectAsState
    val listaCategorias by viewModel.listaCategorias.collectAsState()
    var nombreCategoria by remember { mutableStateOf("") }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Categorías de Películas") }) }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues).fillMaxSize().padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = nombreCategoria,
                    onValueChange = { nombreCategoria = it },
                    label = { Text("Nueva Categoría") },
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = {
                    if (nombreCategoria.isNotBlank()) {
                        viewModel.insertar(nombreCategoria)
                        nombreCategoria = ""
                    }
                }) { Text("Añadir") }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                // CORRECCIÓN: Usamos la lista directamente sin 'count ='
                items(listaCategorias) { categoria ->
                    CategoriaItem(
                        categoria = categoria,
                        onDelete = { viewModel.eliminar(categoria) },
                        onClick = { onCategoriaClick(categoria.id, categoria.nombre) }
                    )
                }
            }
        }
    }
}

@Composable
fun CategoriaItem(
    categoria: CategoriaEntity,
    onDelete: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = categoria.nombre, style = MaterialTheme.typography.bodyLarge)
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}