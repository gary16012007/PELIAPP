package com.gdcj.peliapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.gdcj.peliapp.ui.categoria.CategoriaScreen
import com.gdcj.peliapp.ui.pelicula.PeliculaScreen
import com.gdcj.peliapp.ui.theme.PeliappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PeliappTheme {
                // Contenedor principal que usa el color de fondo del tema
                Surface(color = MaterialTheme.colorScheme.background) {
                    PeliappNavigation()
                }
            }
        }
    }
}

@Composable
fun PeliappNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "categorias" // La app siempre empieza en la lista de categorías
    ) {
        // --- RUTA 1: PANTALLA DE CATEGORÍAS ---
        composable("categorias") {
            CategoriaScreen(
                onCategoriaClick = { id, nombre ->
                    // Al hacer clic, navegamos pasando el ID y el Nombre como argumentos
                    navController.navigate("peliculas/$id/$nombre")
                }
            )
        }

        // --- RUTA 2: PANTALLA DE PELÍCULAS ---
        // Definimos que esta ruta espera un ID (Int) y un Nombre (String)
        composable(
            route = "peliculas/{catId}/{catNombre}",
            arguments = listOf(
                navArgument("catId") { type = NavType.IntType },
                navArgument("catNombre") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            // Extraemos los argumentos de la URL de navegación
            val id = backStackEntry.arguments?.getInt("catId") ?: 0
            val nombre = backStackEntry.arguments?.getString("catNombre") ?: ""

            PeliculaScreen(
                categoriaId = id,
                categoriaNombre = nombre,
                onBack = {
                    navController.popBackStack() // Volver a la pantalla anterior
                }
            )
        }
    }
}