package com.example.aplicacion.domain.usecases

import com.example.aplicacion.domain.entities.Game
import com.example.aplicacion.domain.repositories.GameRepository

class GetGamesUseCase(private val repository: GameRepository) {
    suspend operator fun invoke(): List<Game> {
        return repository.getGames()
    }
}