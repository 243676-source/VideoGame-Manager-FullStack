package com.example.aplicacion.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aplicacion.di.AppModule
import com.example.aplicacion.domain.entities.Game
import com.example.aplicacion.domain.usecases.AddGameUseCase
import com.example.aplicacion.domain.usecases.DeleteGameUseCase
import com.example.aplicacion.domain.usecases.GetGamesUseCase
import com.example.aplicacion.domain.usecases.UpdateGameUseCase
import com.example.aplicacion.presentation.screens.GamesListState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GamesListViewModel : ViewModel() {
    private val repository = AppModule.provideGameRepository()
    private val getGamesUseCase = GetGamesUseCase(repository)
    private val addGameUseCase = AddGameUseCase(repository)
    private val deleteGameUseCase = DeleteGameUseCase(repository)
    private val updateGameUseCase = UpdateGameUseCase(repository) // Añadido

    private val _state = MutableStateFlow(GamesListState())
    val state: StateFlow<GamesListState> = _state.asStateFlow()

    init { loadGames() }

    fun loadGames() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val games = getGamesUseCase()
                _state.update { it.copy(games = games, isLoading = false, error = null) }
            } catch (e: Exception) {
                _state.update { it.copy(error = e.message, isLoading = false) }
            }
        }
    }

    fun onAddGame(titulo: String, plataforma: String, estado: String) {
        viewModelScope.launch {
            try {
                addGameUseCase(
                    Game(
                        id = 0,
                        titulo = titulo,
                        plataforma = plataforma,
                        estado = estado
                    )
                )
                loadGames()
            } catch (e: Exception) { _state.update { it.copy(error = e.message) } }
        }
    }

    fun onUpdateGame(id: Int, titulo: String, plataforma: String, estado: String) {
        viewModelScope.launch {
            try {
                updateGameUseCase(
                    Game(
                        id = id,
                        titulo = titulo,
                        plataforma = plataforma,
                        estado = estado
                    )
                )
                loadGames()
            } catch (e: Exception) { _state.update { it.copy(error = e.message) } }
        }
    }

    fun onDeleteGame(id: Int) {
        viewModelScope.launch {
            try {
                deleteGameUseCase(id)
                loadGames()
            } catch (e: Exception) { _state.update { it.copy(error = e.message) } }
        }
    }
}