package com.example.pokeappcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pokeappcompose.data.PokemonResult
import com.example.pokeappcompose.ui.theme.PokeAppComposeTheme
import com.example.pokeappcompose.viewmodel.PokemonViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PokeAppComposeTheme {
                Scaffold { innerPadding ->
                    PokemonListScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PokemonListScreen(modifier: Modifier = Modifier, viewModel: PokemonViewModel = viewModel()) {
    val pokemonList by viewModel.pokemonList.collectAsState()

    LazyColumn(modifier = modifier) {
        items(pokemonList) { pokemon ->
            PokemonListItem(pokemon = pokemon)
        }
    }
}

@Composable
fun PokemonListItem(pokemon: PokemonResult) {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text(text = "Nombre: ${pokemon.name}")
        Text(text = "URL: ${pokemon.url}")
    }
}