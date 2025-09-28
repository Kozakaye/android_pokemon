package com.example.testpockemonapp.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.testpockemonapp.data.model.Pokemon
import com.example.testpockemonapp.data.model.PokemonBasic
import com.example.testpockemonapp.presentation.components.SimpleImage
import com.example.testpockemonapp.presentation.navigation.Screen
import com.example.testpockemonapp.presentation.viewmodel.MyViewModel
import com.example.testpockemonapp.ui.theme.Black
import com.example.testpockemonapp.ui.theme.LightGray
import com.example.testpockemonapp.ui.theme.MediumGray
import com.example.testpockemonapp.ui.theme.White

@Composable
fun PokemonListScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: MyViewModel = hiltViewModel()
) {
    val lazyState = rememberLazyGridState()
    val pokemons by viewModel.pokemonList.collectAsStateWithLifecycle()

    LaunchedEffect(lazyState) {
        snapshotFlow { lazyState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
            .collect { lastVisible ->
                if (lastVisible == pokemons?.size?.minus(1)) {
                    viewModel.loadMorePokemon()
                }
            }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        state = lazyState,
        modifier = modifier.fillMaxSize()
    ) {
        pokemons?.let {
            items(it) { pokemon ->
                PokemonItem(modifier, navController, pokemon = pokemon)
            }
        }
    }
}

@Composable
fun PokemonItem(
    modifier: Modifier = Modifier,
    navController: NavController,
    pokemon: PokemonBasic
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                color = White,
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 1.dp,
                color = LightGray,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable {
                navController.navigate(route = Screen.PokemonDetailsScreen.route + "/${pokemon.getId()}")
            }
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SimpleImage(
                url = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/${pokemon.getId()}.png",
                contentDescription = pokemon.name,
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = pokemon.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Black
            )

            Text(
                text = "#${pokemon.getId()}",
                fontSize = 12.sp,
                color = MediumGray
            )
        }
    }
}
