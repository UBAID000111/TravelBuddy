package com.example.travelbuddy.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.travelbuddy.screens.HomeScreen
import com.example.travelbuddy.screens.DetailsScreen
import com.example.travelbuddy.model.samplePlaces

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController, samplePlaces)
        }
        composable("details/{index}") { backStackEntry ->
            val index = backStackEntry.arguments?.getString("index")?.toIntOrNull()
            if (index != null && index in samplePlaces.indices) {
                DetailsScreen(navController, samplePlaces[index])
            } else {
                // Index invalid, navigate back or show error
                LaunchedEffect(Unit) {
                    navController.popBackStack()
                }
            }
        }

    }
}
