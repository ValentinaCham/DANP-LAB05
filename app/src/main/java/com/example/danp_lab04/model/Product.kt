package com.example.danp_lab04.model

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val longDescription: String = "",
    val imageUrl: String = "",
    val category: String = "General"
)
