package com.example.appbooks

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.appbooks.ui.theme.AppBooksTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibroListScreen(
    libros: List<Libro>  // Solo recibe datos, no los modifica
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Libros registrados") })
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(libros) { libro ->
                LibroItem(libro = libro)
            }
        }
    }
}

// Componente reutilizable para cada libro en la lista
@Composable
fun LibroItem(libro: Libro) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = libro.titulo,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(text = "Autor: ${libro.autor}")
            Text(text = "Género: ${libro.genero}")
            Text(text = "Año: ${libro.anio}")
            Text(text = "Precio: $${libro.precio}")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LibroListScreenPreview() {
    AppBooksTheme {
        LibroListScreen(
            libros = listOf(
                Libro(1, "Cien años de soledad", "García Márquez", "Realismo mágico", 1967, 12.99, "libro1"),
                Libro(2, "El principito", "Saint-Exupéry", "Fábula", 1943, 8.50, "libro2"),
                Libro(3, "1984", "George Orwell", "Distopía", 1949, 10.00, "libro3")
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LibroItemPreview() {
    AppBooksTheme {
        LibroItem(
            libro = Libro(1, "Cien años de soledad", "García Márquez", "Realismo mágico", 1967, 12.99, "libro1")
        )
    }
}