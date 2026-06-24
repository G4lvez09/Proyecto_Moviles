package com.example.gamestore.domain.usecase

import com.example.gamestore.domain.model.Game
import com.example.gamestore.domain.repository.GameRepository
import javax.inject.Inject

class AddGameUseCase @Inject constructor(
    private val repository: GameRepository
) {
    suspend operator fun invoke(game: Game): Result<Unit> = repository.addGame(game)
}