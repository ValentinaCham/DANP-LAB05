package com.example.danp_lab04.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.danp_lab04.ui.screens.*
import com.example.danp_lab04.viewmodel.StoreViewModel

@Composable
fun AppNavigation(
    onThemeChange: (String) -> Unit
) {
    val navController = rememberNavController()
    val storeViewModel: StoreViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(navController, storeViewModel, onThemeChange)
        }
        composable(
            route = "detail/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStack ->
            val productId = backStack.arguments?.getInt("productId") ?: 0
            DetailScreen(productId, storeViewModel, navController)
        }
        composable("favorites") {
            FavoritesScreen(navController, storeViewModel)
        }
        composable("cart") {
            CartScreen(storeViewModel)
        }
    }
}
