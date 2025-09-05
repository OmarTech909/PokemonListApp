package com.example.pokeappcompose.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokeappcompose.api.RetrofitInstance
import com.example.pokeappcompose.data.PokemonResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PokemonViewModel : ViewModel() {
    private val _pokemonList = MutableStateFlow<List<PokemonResult>>(emptyList())
    val pokemonList: StateFlow<List<PokemonResult>> = _pokemonList

    init {
        fetchPokemonList()
    }

    private fun fetchPokemonList() {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.apiService.getPokemonList()
                _pokemonList.value = response.results
            } catch (e: Exception) {

                _pokemonList.value = emptyList()
            }
        }
    }
}