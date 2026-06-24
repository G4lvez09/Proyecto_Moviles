package com.example.gamestore.data.model

import com.google.firebase.firestore.DocumentSnapshot
import com.example.gamestore.domain.model.Game

// Objeto que representa exactamente lo que vive en Firestore
data class GameDto(
    val nombre: String = "",
    val precio: Double = 0.0,
    val descripcion: String = "",
    val imagenUrl: String = "",
    val genero: String = ""
) {
    // Convierte DTO → Entidad de dominio
    fun toDomain(id: String): Game = Game(
        id = id,
        nombre = nombre,
        precio = precio,
        descripcion = descripcion,
        imagenUrl = imagenUrl,
        genero = genero
    )

    companion object {
        // Convierte DocumentSnapshot de Firestore → DTO
        fun fromDocument(doc: DocumentSnapshot): GameDto? {
            return doc.toObject(GameDto::class.java)
        }

        // Convierte entidad de dominio → mapa para guardar en Firestore
        fun fromDomain(game: Game): Map<String, Any> = mapOf(
            "nombre" to game.nombre,
            "precio" to game.precio,
            "descripcion" to game.descripcion,
            "imagenUrl" to game.imagenUrl,
            "genero" to game.genero
        )
    }
}