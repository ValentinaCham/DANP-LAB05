package com.example.danp_lab04.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.danp_lab04.ui.components.*
import com.example.danp_lab04.viewmodel.StoreViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: StoreViewModel,
    onThemeChange: (String) -> Unit,
) {
    val products by viewModel.filteredProducts.collectAsState(initial = emptyList())
    val searchQuery by viewModel.searchQuery.collectAsState()
    val favorites by viewModel.favorites.collectAsState()
    val categories = listOf("Electronics", "Accessories", "Home", "Fashion")
    var selectedCategory by remember { mutableStateOf("Electronics") }

    Scaffold(
        topBar = {
            AppToolbar(
                title = "Modular Store",
                actions = {
                    IconButton(onClick = { navController.navigate("favorites") }) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favorites")
                    }
                    IconButton(onClick = { navController.navigate("cart") }) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            SearchBar(
                query = searchQuery,
                onQueryChange = { viewModel.onSearchQueryChange(it) }
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                item {
                    Text(
                        text = "Temas Disponibles",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.outline,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    ThemeSelector { onThemeChange(it.name) }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Categorías",
                            style = MaterialTheme.typography.headlineMedium
                        )
                        TextButton(onClick = {}) {
                            Text("Ver todas", color = MaterialTheme.colorScheme.primary)
                        }
                    }
                    
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        items(categories) { category ->
                            CategoryCard(
                                categoryName = category,
                                isSelected = category == selectedCategory,
                                onCategoryClick = { selectedCategory = it }
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                }

                items(products) { product ->
                    ProductCard(
                        product = product,
                        isFavorite = favorites.contains(product.id),
                        onViewDetail = {
                            navController.navigate("detail/${it.id}")
                        },
                        onToggleFavorite = { viewModel.toggleFavorite(it) },
                        onAddToCart = { viewModel.addToCart(it) }
                    )
                }
            }
        }
    }
}
