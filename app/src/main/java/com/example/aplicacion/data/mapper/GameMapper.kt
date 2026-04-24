package com.example.aplicacion.data.mapper

import com.example.aplicacion.data.datasources.remote.models.GameDto
import com.example.aplicacion.domain.entities.Game

fun GameDto.toDomain(): Game {
    return Game(
        id = id ?: 0,
        titulo = titulo ?: "",
        plataforma = plataforma ?: "",
        estado = estado ?: ""
    )
}

fun Game.toDto(): GameDto {
    return GameDto(
        id = id,
        titulo = titulo,
        plataforma = plataforma,
        estado = estado
    )
}