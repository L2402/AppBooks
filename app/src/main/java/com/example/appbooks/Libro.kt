package com.example.appbooks

data class Libro (
    val id: Int,
    val titulo: String,
    val autor: String,
    val genero: String,
    val anio: Int,
    val precio: Double,
    val imagenUrl: String
)