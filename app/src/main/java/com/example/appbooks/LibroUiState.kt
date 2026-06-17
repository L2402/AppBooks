package com.example.appbooks

data class LibroUiState(
    val listaLibros: List<Libro> = listOf(
        Libro(1, "Cien años de soledad", "Gabriel García Márquez", "Realismo mágico", 1967, 12.99, "cienanossoledad"),
        Libro(2, "El principito", "Antoine de Saint-Exupéry", "Fábula", 1943, 8.50, "elprincipito"),
        Libro(3, "1984", "George Orwell", "Distopía", 1949, 10.00, "_984")
    ),
    // Estado del formulario
    val nuevoLibroTitulo: String = "",
    val nuevoLibroAutor: String = "",
    val nuevoLibroGenero: String = "",
    val nuevoLibroAnio: String = "",
    val nuevoLibroPrecio: String = ""
)
