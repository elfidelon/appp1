package com.example.appp1.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.*
import androidx.navigation.compose.*
import com.example.appp1.screens.*

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {

        composable("list") {
            ComponentListScreen(navController)
        }

        composable(
            route = "detail/{componentId}",
            arguments = listOf(navArgument("componentId") {
                type = NavType.StringType
            })
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getString("componentId") ?: ""

            ComponentDetailScreen(navController, id)
        }
    }
}