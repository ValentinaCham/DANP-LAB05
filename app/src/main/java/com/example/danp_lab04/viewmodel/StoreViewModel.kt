package com.example.danp_lab04.viewmodel

import androidx.lifecycle.ViewModel
import com.example.danp_lab04.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine

class StoreViewModel : ViewModel() {
    private val _products = MutableStateFlow(
        listOf(
            Product(
                id = 1, 
                name = "Laptop Gamer", 
                description = "RTX 4070 + Ryzen 9, extreme performance for creators and gamers.", 
                price = 2500.0, 
                longDescription = "The ultimate gaming laptop with NVIDIA RTX 4070 and AMD Ryzen 9 processor. Features a 165Hz display and RGB keyboard. Engineered for maximum performance and thermal efficiency.", 
                imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuCJBPZdVl5f7ZHXMXMyfcoHiQcjWp77ga8NV94Yt2rThZOWMoa_M5J6z_7t_I-imdvPHReUx8vxbLwEnQ-njT-hXvdh7WY9Q_8LSE6_Whz2az08E9f6EaJvGyFjrIa4R-brIqnPwDFGZ9KLdLzOkWSoBwDrayuof3UR123t6XSBNMVdcEKdQznTKUepSeQTJostJ4IG3awNf76cF7AbHeRXzJWA4U-jjm73Gs2EZih4YAlep02m6X8KMdh2XUCrCR4-0gdYLuLS3qM", 
                category = "Electronics"
            ),
            Product(
                id = 2, 
                name = "Mechanical Keyboard", 
                description = "RGB Switch Blue, tactile response and modular keycap system.", 
                price = 120.0, 
                longDescription = "A professional mechanical keyboard with a minimalist white and lavender color scheme, featuring high-quality PBT keycaps and a compact modular layout.", 
                imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuAVJAS3eDL4V7EbPRMbFeVvkqqLpTuWsrcFDHcUCkwl7fIHh0UZ-Ct2ia9jSTUrswRyWx1xQ3K973xfVIhY2V1yHuaLrgnBmk4ecZ5Sb2ARn9njfCAgA9U8dXmQLJCVku-9wbiCDYA_t8TTB-yfOEcg5Hsbq8HJhnF1F2TptFrKlCcZI5g-HEtHkekQiDuKADit8fdFepmA9id_5HJRnZ0r9fzdj_xvyeUsf1EuCgO3zJjL-ABh2FVGSkOOhD2pq1eB9YgcgzMyZHU", 
                category = "Accessories"
            ),
            Product(
                id = 3, 
                name = "Pro Gaming Mouse", 
                description = "16000 DPI, ergonomic design with programmable LEDs.", 
                price = 89.0, 
                longDescription = "A professional-grade ergonomic gaming mouse in matte black with subtle programmable LED lighting. Designed for precision and high-end hardware quality.", 
                imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuDMBcmi4URL7wNM7HF38jph_E1jzH4ccBE2Wl7-LyegGhdm9uus5g1_3Nr9hMJ9mJtyjKnLo2E7FdFaacqkMo634iTU_DvwztOdACZ06xcLBb-eKh5our-JBUwrmp8EM6fW1aRg8zfHPJoSCYSHkhWtRZnEbKBwBuG7PMBHM8sUGUU-v0K9fuyRGEsOgZiLmF_HCD4vLVYGyaO5cLtH_aiCLSibAjleWUmrAuH_fv5p1IbNPWcRIdF8nj9bdS9EoT-gicOP0Dlvdh8", 
                category = "Accessories"
            ),
            Product(
                id = 4, 
                name = "Wireless Headset", 
                description = "High-fidelity over-ear gaming headphones.", 
                price = 129.0, 
                longDescription = "High-fidelity over-ear gaming headphones featuring a minimalist white and silver design. The headset has plush ear cushions and a sleek retractable microphone.", 
                imageUrl = "https://lh3.googleusercontent.com/aida-public/AB6AXuCLRJCs8HJMfSv5fE13L8N_DQ_SWBWvQ2IpkUDdRq_l1K185G5CAUxvQM7zSn7BhpVg3Zxud26aspW6d1rIFnVZTp1Yw2yTCIYzs2_Getwh1NcLSEH0Gnqhu-sinG-ehLy0TBidRmvh_yi5a_HTQlZclLeGePX7akeAlmAtVN1GHGqXXu04WUnbH65k0DxpNbH49fo1pY5RDZyflrzGeA8S46MolS7-w-cLS4pv8BzRU504mvlASb85t3pnug4TyBSdlelcdOCdNVo", 
                category = "Accessories"
            )
        )
    )
    val products: StateFlow<List<Product>> = _products.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _favorites = MutableStateFlow<Set<Int>>(emptySet())
    val favorites: StateFlow<Set<Int>> = _favorites.asStateFlow()

    private val _cart = MutableStateFlow<List<Product>>(emptyList())
    val cart: StateFlow<List<Product>> = _cart.asStateFlow()

    val filteredProducts = combine(_products, _searchQuery) { products, query ->
        if (query.isEmpty()) {
            products
        } else {
            products.filter { 
                it.name.contains(query, ignoreCase = true) || 
                it.description.contains(query, ignoreCase = true) 
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun toggleFavorite(productId: Int) {
        val current = _favorites.value
        if (current.contains(productId)) {
            _favorites.value = current - productId
        } else {
            _favorites.value = current + productId
        }
    }

    fun addToCart(product: Product) {
        _cart.value = _cart.value + product
    }

    fun removeFromCart(product: Product) {
        _cart.value = _cart.value.filter { it.id != product.id }
    }
}
