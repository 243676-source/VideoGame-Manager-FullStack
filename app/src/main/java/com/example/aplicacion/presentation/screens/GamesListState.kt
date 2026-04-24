package com.example.aplicacion.presentation.screens

import com.example.aplicacion.domain.entities.Game

data class GamesListState(
    val games: List<Game> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)