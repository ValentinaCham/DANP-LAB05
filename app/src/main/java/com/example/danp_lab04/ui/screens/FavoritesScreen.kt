package com.example.danp_lab04.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.danp_lab04.ui.components.AppToolbar
import com.example.danp_lab04.ui.components.ProductCard
import com.example.danp_lab04.viewmodel.StoreViewModel

@Composable
fun FavoritesScreen(
    navController: NavController,
    viewModel: StoreViewModel
) {
    val allProducts by viewModel.products.collectAsState()
    val favoritesIds by viewModel.favorites.collectAsState()
    val favoriteProducts = allProducts.filter { favoritesIds.contains(it.id) }

    Scaffold(
        topBar = { AppToolbar(title = "Favoritos") }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            if (favoriteProducts.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = "No tienes productos favoritos aún.", style = MaterialTheme.typography.bodyLarge)
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(favoriteProducts) { product ->
                        ProductCard(
                            product = product,
                            isFavorite = true,
                            onViewDetail = { navController.navigate("detail/${it.id}") },
                            onToggleFavorite = { viewModel.toggleFavorite(it) },
                            onAddToCart = { viewModel.addToCart(it) }
                        )
                    }
                }
            }
        }
    }
}
