package com.example.aplicacion.domain.usecases

import com.example.aplicacion.domain.entities.Game
import com.example.aplicacion.domain.repositories.GameRepository

class UpdateGameUseCase(private val repository: GameRepository) {
    suspend operator fun invoke(game: Game) {
        repository.updateGame(game)
    }
}