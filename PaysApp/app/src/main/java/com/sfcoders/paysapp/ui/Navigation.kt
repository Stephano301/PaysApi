package com.sfcoders.paysapp.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sfcoders.paysapp.viewmodel.PaysViewModel

@Composable
fun Navigation() {
    val navController = rememberNavController()
    val viewModel: PaysViewModel = viewModel()

    NavHost(navController = navController, startDestination = "liste") {

        composable("liste") {
            ListePaysScreen(navController = navController, viewModel = viewModel)
        }

        composable("ajouter") {
            AjouterPaysScreen(navController = navController, viewModel = viewModel)
        }

        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            DetailPaysScreen(navController = navController, viewModel = viewModel, paysId = id)
        }

        composable(
            route = "modifier/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            ModifierPaysScreen(navController = navController, viewModel = viewModel, paysId = id)
        }
    }
}