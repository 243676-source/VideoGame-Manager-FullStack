package com.example.aplicacion.data.repositories

import com.example.aplicacion.data.datasources.remote.api.GameApi
import com.example.aplicacion.domain.entities.Game
import com.example.aplicacion.domain.repositories.GameRepository
import com.example.aplicacion.data.mapper.toDomain
import com.example.aplicacion.data.mapper.toDto

class GameRepositoryImpl(
    private val api: GameApi
) : GameRepository {

    override suspend fun getGames(): List<Game> {
        return api.getGames().map { it.toDomain() }
    }

    override suspend fun getGameById(id: Int): Game? {
        return null
    }

    override suspend fun updateGame(game: Game) {
        val dto = game.toDto()
        api.updateGame(game.id, dto)
    }

    override suspend fun insertGame(game: Game) {
        val dto = game.toDto()
        api.addGame(dto)
    }

    override suspend fun deleteGame(id: Int) {
        api.deleteGame(id)
    }
}