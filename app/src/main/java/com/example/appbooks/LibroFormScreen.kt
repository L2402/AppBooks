package com.example.appbooks

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.appbooks.ui.theme.AppBooksTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibroFormScreen(
    uiState: LibroUiState,
    onTituloChange: (String) -> Unit,
    onAutorChange: (String) -> Unit,
    onGeneroChange: (String) -> Unit,
    onAnioChange: (String) -> Unit,
    onPrecioChange: (String) -> Unit,
    onGuardar: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Nuevo Libro") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TextField(
                value = uiState.nuevoLibroTitulo,
                onValueChange = onTituloChange,
                label = { Text("Título") },
                modifier = Modifier.fillMaxWidth()
            )
            TextField(
                value = uiState.nuevoLibroAutor,
                onValueChange = onAutorChange,
                label = { Text("Autor") },
                modifier = Modifier.fillMaxWidth()
            )
            TextField(
                value = uiState.nuevoLibroGenero,
                onValueChange = onGeneroChange,
                label = { Text("Género") },
                modifier = Modifier.fillMaxWidth()
            )
            TextField(
                value = uiState.nuevoLibroAnio,
                onValueChange = onAnioChange,
                label = { Text("Año") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            TextField(
                value = uiState.nuevoLibroPrecio,
                onValueChange = onPrecioChange,
                label = { Text("Precio") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    // Validación básica antes de guardar
                    if (uiState.nuevoLibroTitulo.isNotBlank() && uiState.nuevoLibroAutor.isNotBlank()) {
                        onGuardar()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar libro")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LibroFormScreenPreview() {
    AppBooksTheme {
        LibroFormScreen(
            uiState = LibroUiState(),
            onTituloChange = {},
            onAutorChange = {},
            onGeneroChange = {},
            onAnioChange = {},
            onPrecioChange = {},
            onGuardar = {}
        )
    }
}
