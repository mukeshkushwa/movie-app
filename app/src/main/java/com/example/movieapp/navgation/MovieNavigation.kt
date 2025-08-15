package com.example.movieapp.navgation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.movieapp.screens.details.DetailsScreen
import com.example.movieapp.screens.home.HomeScreen

@Composable
fun MovieNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = MovieScreens.HomeScreen.name
    ) {
        // Home Screen
        composable(MovieScreens.HomeScreen.name) {
            HomeScreen(navController = navController)
        }

        // Details Screen with argument
        composable("${MovieScreens.DetailsScreen.name}/{movie}") { backStackEntry ->
            val movie = backStackEntry.arguments?.getString("movie")
            DetailsScreen(navController = navController, movie = movie)
        }
    }
}
