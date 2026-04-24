package com.example.aplicacion.domain.repositories

import com.example.aplicacion.domain.entities.Game

interface GameRepository {
    suspend fun getGames(): List<Game>
    suspend fun getGameById(id: Int): Game?
    suspend fun insertGame(game: Game)
    suspend fun updateGame(game: Game)
    suspend fun deleteGame(id: Int)
}