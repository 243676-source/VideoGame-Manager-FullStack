package com.example.aplicacion.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.aplicacion.domain.entities.Game
import com.example.aplicacion.presentation.components.GameCard
import com.example.aplicacion.presentation.viewmodels.GamesListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamesListScreen(viewModel: GamesListViewModel) {
    val state by viewModel.state.collectAsState()

    var showDialog by remember { mutableStateOf(false) }
    var selectedGame by remember { mutableStateOf<Game?>(null) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Mi Colección de Juegos") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                selectedGame = null
                showDialog = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Juego")
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }

            state.error?.let {
                Text(it, color = Color.Red, modifier = Modifier.align(Alignment.Center))
            }

            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(state.games) { game ->
                    GameCard(
                        game = game,
                        onDelete = { viewModel.onDeleteGame(game.id) },
                        onEdit = {
                            selectedGame = game
                            showDialog = true
                        }
                    )
                }
            }

            if (showDialog) {
                GameDialog(
                    game = selectedGame,
                    onDismiss = { showDialog = false },
                    onConfirm = { t, p, e ->
                        if (selectedGame == null) {
                            viewModel.onAddGame(t, p, e)
                        } else {
                            viewModel.onUpdateGame(selectedGame!!.id, t, p, e)
                        }
                        showDialog = false
                    }
                )
            }
        }
    }
}

@Composable
fun GameDialog(
    game: Game?,
    onDismiss: () -> Unit,
    onConfirm: (String, String, String) -> Unit
) {
    var titulo by remember { mutableStateOf(game?.titulo ?: "") }
    var plataforma by remember { mutableStateOf(game?.plataforma ?: "") }
    var estado by remember { mutableStateOf(game?.estado ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (game == null) "Nuevo Juego" else "Editar Juego") },
        text = {
            Column {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = plataforma,
                    onValueChange = { plataforma = it },
                    label = { Text("Plataforma") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = estado,
                    onValueChange = { estado = it },
                    label = { Text("Estado") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(titulo, plataforma, estado) }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}