package com.example.gamestore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.gamestore.data.repository.AuthRepositoryImpl
import com.example.gamestore.data.repository.GameRepositoryImpl
import com.example.gamestore.domain.usecase.AddGameUseCase
import com.example.gamestore.domain.usecase.GetGamesUseCase
import com.example.gamestore.ui.auth.AuthViewModel
import com.example.gamestore.ui.games.GameViewModel
import com.example.gamestore.ui.navigation.AppNavigation
import com.example.gamestore.ui.theme.GamestoreTheme
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Creamos las instancias manualmente (sin Hilt)
        val authRepository = AuthRepositoryImpl()
        val gameRepository = GameRepositoryImpl(FirebaseFirestore.getInstance())

        val authViewModel = AuthViewModel(authRepository)
        val gameViewModel = GameViewModel(
            getGamesUseCase = GetGamesUseCase(gameRepository),
            addGameUseCase = AddGameUseCase(gameRepository)
        )

        setContent {
            GamestoreTheme {
                AppNavigation(
                    authViewModel = authViewModel,
                    gameViewModel = gameViewModel
                )
            }
        }
    }
}