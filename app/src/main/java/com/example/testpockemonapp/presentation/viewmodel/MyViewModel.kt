package com.example.testpockemonapp.presentation.viewmodel

import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testpockemonapp.data.model.Pokemon
import com.example.testpockemonapp.data.model.PokemonBasic
import com.example.testpockemonapp.domain.Repository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyViewModel @Inject constructor(
    val repository: Repository
) : ViewModel() {
    private val _pokemonList = MutableStateFlow<List<PokemonBasic>?>(null)
    val pokemonList = _pokemonList.asStateFlow()

    private var _offset = 0
    private val _limit = 20


    init {
        viewModelScope.launch(Dispatchers.IO) {
            val result = repository.getPokemonList(_offset, _limit)
            _pokemonList.value = result.results
        }
    }

    fun loadMorePokemon() {
        viewModelScope.launch(Dispatchers.IO) {
            _offset += _limit
            val result = repository.getPokemonList(_offset, _limit)
            val currentList = _pokemonList.value ?: emptyList()
            _pokemonList.value = currentList + result.results
        }
    }

    private val _favorites = MutableStateFlow<Set<Int>>(emptySet())
    val favorites = _favorites.asStateFlow()

    fun toggleFavorite(pokemonId: Int) {
        val currentFavorites = _favorites.value.toMutableSet()
        if (currentFavorites.contains(pokemonId)) {
            currentFavorites.remove(pokemonId)
        } else {
            currentFavorites.add(pokemonId)
        }
        _favorites.value = currentFavorites
    }

    fun isFavorite(pokemonId: Int): Boolean {
        return _favorites.value.contains(pokemonId)
    }

    fun getFavoritesCount(): Int {
        return _favorites.value.size
    }

    fun deletePokemon(pokemonId: Int) {
        val currentList = _pokemonList.value?.toMutableList() ?: return
        val index = currentList.indexOfFirst { it.getId() == pokemonId }
        if (index != -1) {
            currentList[index] = currentList[index].copy(isDeleted = true)
            _pokemonList.value = currentList
        }


        if (isFavorite(pokemonId)) {
            toggleFavorite(pokemonId)
        }
    }

    suspend fun getPokemonDetails(pokemonId: String): Pokemon? {
        return try {
            repository.getPokemonDetails(pokemonId)
        } catch (e: Exception) {
            null
        }
    }

    fun getActivePokemonList(): List<PokemonBasic> {
        return _pokemonList.value?.filter { !it.isDeleted } ?: emptyList()

    }
}