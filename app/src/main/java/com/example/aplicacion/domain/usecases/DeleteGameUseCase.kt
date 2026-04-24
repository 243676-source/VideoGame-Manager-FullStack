package com.example.aplicacion.domain.usecases

import com.example.aplicacion.domain.repositories.GameRepository

class DeleteGameUseCase(private val repository: GameRepository) {
    suspend operator fun invoke(id: Int) {
        repository.deleteGame(id)
    }
}