package com.example.appbooks

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavegacionApp() {

    val navController = rememberNavController()

    //EL PADRE - aquí vive la lista, estado elevado
    val listaLibros = remember {
        mutableStateListOf(
            Libro(1, "Cien años de soledad", "Gabriel García Márquez", "Realismo mágico", 1967, 12.99, "cienanossoledad"),
            Libro(2, "El principito", "Antoine de Saint-Exupéry", "Fábula", 1943, 8.50, "elprincipito"),
            Libro(3, "1984", "George Orwell", "Distopía", 1949, 10.00, "_984")
        )
    }

    NavHost(
        navController = navController,
        startDestination = "inicio"
    ) {
        composable("inicio") {
            PantallaPrincipal(
                onNuevoLibro = { navController.navigate("formulario") },
                onVerLibros = { navController.navigate("lista") }
            )
        }
        composable("formulario") {
            LibroFormScreen(
                onGuardar = { libro ->
                    listaLibros.add(libro)
                    navController.popBackStack() // Regresa a inicio al guardar
                }
            )
        }
        composable("lista") {
            LibroListScreen(libros = listaLibros)
        }
    }
}