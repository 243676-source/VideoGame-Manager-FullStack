package com.example.aplicacion.data.datasources.remote.models

data class GameDto(
    val id: Int,
    val titulo: String,
    val plataforma: String,
    val estado: String?
)