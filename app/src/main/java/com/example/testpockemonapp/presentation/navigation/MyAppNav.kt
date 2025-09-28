package com.example.testpockemonapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.testpockemonapp.presentation.screen.PokemonListScreen

@Composable
fun MyAppNav(modifier: Modifier = Modifier) {
    val navController: NavHostController = rememberNavController()

    NavHost(
        startDestination = Screen.PokemonListScreen.route,
        navController = navController
    ){
        composable(Screen.PokemonListScreen.route){
            PokemonListScreen(navController = navController)
        }
        composable(Screen.PokemonDetailsScreen.route + "/{pokemonId}"){

        }
    }
}