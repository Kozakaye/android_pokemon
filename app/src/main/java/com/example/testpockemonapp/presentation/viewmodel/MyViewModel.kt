package com.example.testpockemonapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
): ViewModel() {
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

}