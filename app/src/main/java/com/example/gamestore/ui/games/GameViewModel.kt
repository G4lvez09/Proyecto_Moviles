package com.example.gamestore.ui.games

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamestore.domain.model.Game
import com.example.gamestore.domain.usecase.AddGameUseCase
import com.example.gamestore.domain.usecase.GetGamesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

data class GameUiState(
    val games: List<Game> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)

class GameViewModel(
    private val getGamesUseCase: GetGamesUseCase,
    private val addGameUseCase: AddGameUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState

    init {
        // Se suscribe al Flow en cuanto se crea el ViewModel
        loadGames()
    }

    private fun loadGames() {
        viewModelScope.launch {
            getGamesUseCase()
                .catch { e ->
                    _uiState.value = GameUiState(
                        isLoading = false,
                        errorMessage = e.message
                    )
                }
                .collect { games ->
                    _uiState.value = GameUiState(
                        games = games,
                        isLoading = false
                    )
                }
        }
    }

    fun addGame(game: Game) {
        viewModelScope.launch {
            addGameUseCase(game).onFailure { e ->
                _uiState.value = _uiState.value.copy(errorMessage = e.message)
            }
        }
    }
}