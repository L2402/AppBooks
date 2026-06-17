package com.example.appbooks

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LibroViewModel : ViewModel() {

    // Privado y mutable - solo el ViewModel puede cambiarlo
    private val _uiState = MutableStateFlow(LibroUiState())

    // Público y de solo lectura - las pantallas solo pueden leerlo
    val uiState: StateFlow<LibroUiState> = _uiState.asStateFlow()

    // Funciones para actualizar cada campo del formulario
    fun actualizarTitulo(nuevo: String) {
        _uiState.update { it.copy(nuevoLibroTitulo = nuevo) }
    }

    fun actualizarAutor(nuevo: String) {
        _uiState.update { it.copy(nuevoLibroAutor = nuevo) }
    }

    fun actualizarGenero(nuevo: String) {
        _uiState.update { it.copy(nuevoLibroGenero = nuevo) }
    }

    fun actualizarAnio(nuevo: String) {
        _uiState.update { it.copy(nuevoLibroAnio = nuevo) }
    }

    fun actualizarPrecio(nuevo: String) {
        _uiState.update { it.copy(nuevoLibroPrecio = nuevo) }
    }

    // Función para agregar un libro nuevo usando el estado del formulario y luego limpiarlo
    fun agregarLibro() {
        val estado = _uiState.value
        
        // Creamos el nuevo objeto Libro
        val nuevoLibro = Libro(
            id = (0..9999).random(),
            titulo = estado.nuevoLibroTitulo,
            autor = estado.nuevoLibroAutor,
            genero = estado.nuevoLibroGenero,
            anio = estado.nuevoLibroAnio.toIntOrNull() ?: 0,
            precio = estado.nuevoLibroPrecio.toDoubleOrNull() ?: 0.0,
            imagenUrl = "libro_default"
        )

        // Actualizamos la lista y reseteamos los campos del formulario
        _uiState.update { estadoActual ->
            estadoActual.copy(
                listaLibros = estadoActual.listaLibros + nuevoLibro,
                nuevoLibroTitulo = "",
                nuevoLibroAutor = "",
                nuevoLibroGenero = "",
                nuevoLibroAnio = "",
                nuevoLibroPrecio = ""
            )
        }
    }
}
