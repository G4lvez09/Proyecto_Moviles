package com.example.gamestore.domain.model

data class Game(
    val id: String = "",
    val nombre: String = "",
    val precio: Double = 0.0,
    val descripcion: String = "",
    val imagenUrl: String = "",
    val genero: String = ""
)