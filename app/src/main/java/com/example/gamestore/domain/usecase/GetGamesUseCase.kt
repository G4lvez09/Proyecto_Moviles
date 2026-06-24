package com.example.gamestore.domain.usecase

import com.example.gamestore.domain.model.Game
import com.example.gamestore.domain.repository.GameRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetGamesUseCase @Inject constructor(
    private val repository: GameRepository
) {
    // El operador invoke() permite llamarlo como función: getGamesUseCase()
    operator fun invoke(): Flow<List<Game>> = repository.getGames()
}