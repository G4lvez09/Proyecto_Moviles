package com.example.gamestore.domain.repository

import com.example.gamestore.domain.model.Game
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    fun getGames(): Flow<List<Game>>
    suspend fun addGame(game: Game): Result<Unit>
    suspend fun deleteGame(gameId: String): Result<Unit>
}