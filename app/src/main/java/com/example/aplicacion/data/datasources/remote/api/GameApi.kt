package com.example.aplicacion.data.datasources.remote.api

import com.example.aplicacion.data.datasources.remote.models.GameDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface GameApi {
    @GET("juegos")
    suspend fun getGames(): List<GameDto>

    @POST("juegos")
    suspend fun addGame(@Body game: GameDto)

    @PUT("juegos/{id}")
    suspend fun updateGame(@Path("id") id: Int, @Body game: GameDto)

    @DELETE("juegos/{id}")
    suspend fun deleteGame(@Path("id") id: Int)
}