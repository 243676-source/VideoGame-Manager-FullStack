package com.example.aplicacion.di

import com.example.aplicacion.core.network.RetrofitClient
import com.example.aplicacion.data.datasources.remote.api.GameApi
import com.example.aplicacion.data.repositories.GameRepositoryImpl
import com.example.aplicacion.domain.repositories.GameRepository

object AppModule {

    private val api: GameApi by lazy {
        RetrofitClient.instance.create(GameApi::class.java)
    }

    fun provideGameRepository(): GameRepository {
        return GameRepositoryImpl(api)
    }
}