package com.example.gamestore.ui.games

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gamestore.domain.model.Game

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameListScreen(viewModel: GameViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("🎮 Game Store") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar juego")
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            when {
                uiState.isLoading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                uiState.errorMessage != null -> Text(
                    text = "Error: ${uiState.errorMessage}",
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.error
                )
                uiState.games.isEmpty() -> Text(
                    text = "No hay juegos aún. ¡Agrega el primero!",
                    modifier = Modifier.align(Alignment.Center)
                )
                else -> LazyColumn {
                    items(uiState.games, key = { it.id }) { game ->
                        GameCard(game = game)
                    }
                }
            }
        }
    }

    if (showDialog) {
        AddGameDialog(
            onDismiss = { showDialog = false },
            onConfirm = { game ->
                viewModel.addGame(game)
                showDialog = false
            }
        )
    }
}

@Composable
fun GameCard(game: Game) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = game.nombre, style = MaterialTheme.typography.titleMedium)
            Text(text = game.genero, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = game.descripcion, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$${game.precio}",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun AddGameDialog(onDismiss: () -> Unit, onConfirm: (Game) -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Agregar juego") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = nombre, onValueChange = { nombre = it },
                    label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = precio, onValueChange = { precio = it },
                    label = { Text("Precio") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = genero, onValueChange = { genero = it },
                    label = { Text("Género") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = descripcion, onValueChange = { descripcion = it },
                    label = { Text("Descripción") }, modifier = Modifier.fillMaxWidth(),
                    minLines = 2)
            }
        },
        confirmButton = {
            Button(onClick = {
                onConfirm(Game(
                    nombre = nombre,
                    precio = precio.toDoubleOrNull() ?: 0.0,
                    descripcion = descripcion,
                    genero = genero
                ))
            }) { Text("Guardar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}