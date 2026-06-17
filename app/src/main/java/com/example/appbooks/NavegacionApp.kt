package com.example.appbooks

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavegacionApp(
    libroViewModel: LibroViewModel = viewModel()
) {

    val navController = rememberNavController()

    // El estado ahora vive en el ViewModel, se consume de forma reactiva
    val uiState by libroViewModel.uiState.collectAsStateWithLifecycle()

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
                uiState = uiState,
                onTituloChange = { libroViewModel.actualizarTitulo(it) },
                onAutorChange = { libroViewModel.actualizarAutor(it) },
                onGeneroChange = { libroViewModel.actualizarGenero(it) },
                onAnioChange = { libroViewModel.actualizarAnio(it) },
                onPrecioChange = { libroViewModel.actualizarPrecio(it) },
                onGuardar = {
                    libroViewModel.agregarLibro()
                    navController.popBackStack()
                }
            )
        }
        composable("lista") {
            LibroListScreen(libros = uiState.listaLibros)
        }
    }
}
