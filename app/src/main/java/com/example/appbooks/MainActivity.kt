@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.appbooks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.appbooks.ui.theme.AppBooksTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppBooksTheme {
                NavegacionApp()
                }
            }
        }
    }

@Composable
fun PantallaPrincipal(
    modifier: Modifier = Modifier,
    onNuevoLibro: () -> Unit = {}, //Para navegación
    onVerLibros: () -> Unit = {} //Para navegación también
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("AppBooks") })
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Bienvenido a AppBooks 📚")
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                modifier = Modifier,
                onClick = onNuevoLibro
            ){
                Text(text = "Crear nuevo registro")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                modifier = Modifier,
                onClick = onVerLibros
            ){
                Text(text="Ver libros registrados")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaPrincipalPreview() {
    AppBooksTheme {
        PantallaPrincipal()
    }
}