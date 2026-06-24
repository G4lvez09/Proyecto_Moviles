package com.example.gamestore.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.example.gamestore.data.model.GameDto
import com.example.gamestore.domain.model.Game
import com.example.gamestore.domain.repository.GameRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class GameRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : GameRepository {

    // Nombre de la colección en Firestore
    private val gamesCollection = firestore.collection("juegos")

    /**
     * Escucha cambios en tiempo real usando callbackFlow.
     * Cada vez que alguien agrega o elimina un juego, la UI se actualiza automáticamente.
     */
    override fun getGames(): Flow<List<Game>> = callbackFlow {
        val listener = gamesCollection
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error) // propaga el error al Flow
                    return@addSnapshotListener
                }
                val games = snapshot?.documents?.mapNotNull { doc ->
                    GameDto.fromDocument(doc)?.toDomain(doc.id)
                } ?: emptyList()

                trySend(games) // emite la lista actualizada
            }

        // Se ejecuta cuando el Flow se cancela (ej. la pantalla se cierra)
        awaitClose { listener.remove() }
    }

    /**
     * Agrega un nuevo juego. Firestore genera el ID automáticamente.
     */
    override suspend fun addGame(game: Game): Result<Unit> {
        return try {
            gamesCollection.add(GameDto.fromDomain(game)).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Elimina un juego por su ID de documento.
     */
    override suspend fun deleteGame(gameId: String): Result<Unit> {
        return try {
            gamesCollection.document(gameId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}