package com.example.testpockemonapp.domain

import com.example.testpockemonapp.data.model.Pokemon
import com.example.testpockemonapp.data.model.PokemonListResponse

interface Repository {
    suspend fun getPokemonList(offset: Int, limit: Int): PokemonListResponse

    suspend fun getPokemonDetails(name: String): Pokemon
}
