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

    // Función para agregar un libro nuevo
    fun agregarLibro(libro: Libro) {
        _uiState.update { estadoActual ->
            estadoActual.copy(
                listaLibros = estadoActual.listaLibros + libro
            )
        }
    }
}