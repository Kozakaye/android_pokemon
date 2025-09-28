package com.example.testpockemonapp.data.repository

import com.example.testpockemonapp.data.api.PokemonApiService
import com.example.testpockemonapp.data.model.Pokemon
import com.example.testpockemonapp.data.model.PokemonListResponse
import com.example.testpockemonapp.domain.Repository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RepositoryImpl @Inject constructor(
    val apiService: PokemonApiService
): Repository {
    override suspend fun getPokemonList(
        offset: Int,
        limit: Int
    ): PokemonListResponse {
        apiService.getPokemonList(offset, limit).let {
            return it
        }
    }

    override suspend fun getPokemonDetails(name: String): Pokemon {
        apiService.getPokemonDetails(name).let {
            return it
        }
    }
}