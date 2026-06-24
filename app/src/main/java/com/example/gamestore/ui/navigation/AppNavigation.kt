package com.example.gamestore.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gamestore.ui.auth.AuthViewModel
import com.example.gamestore.ui.auth.LoginScreen
import com.example.gamestore.ui.games.GameListScreen
import com.example.gamestore.ui.games.GameViewModel

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object GameList : Screen("game_list")
}

@Composable
fun AppNavigation(
    authViewModel: AuthViewModel,
    gameViewModel: GameViewModel
) {
    val navController = rememberNavController()

    // Decide la pantalla inicial según si el usuario ya está logueado
    val startDestination = if (authViewModel.isLoggedIn()) {
        Screen.GameList.route
    } else {
        Screen.Login.route
    }

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.GameList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.GameList.route) {
            GameListScreen(viewModel = gameViewModel)
        }
    }
}