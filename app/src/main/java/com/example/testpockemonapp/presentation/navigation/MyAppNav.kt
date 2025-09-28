package com.example.testpockemonapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.testpockemonapp.data.model.Pokemon
import com.example.testpockemonapp.presentation.screen.PokemonDetailsScreen
import com.example.testpockemonapp.presentation.screen.PokemonListScreen
import com.example.testpockemonapp.presentation.viewmodel.MyViewModel

@Composable
fun MyAppNav(
    modifier: Modifier = Modifier,
    viewModel: MyViewModel = hiltViewModel()
) {
    val navController: NavHostController = rememberNavController()

    NavHost(
        startDestination = Screen.PokemonListScreen.route,
        navController = navController
    ) {
        composable(Screen.PokemonListScreen.route) {
            PokemonListScreen(navController = navController)
        }
        composable(Screen.PokemonDetailsScreen.route + "/{pokemonId}") { backStackEntry ->
            val pokemonId = backStackEntry.arguments?.getString("pokemonId")
            var pokemon by remember { mutableStateOf<Pokemon?>(null) }
            LaunchedEffect(pokemonId) {
                pokemon = viewModel.getPokemonDetails(pokemonId ?: "")
            }
            pokemon?.let {
                PokemonDetailsScreen(it)
            }
        }
    }
}