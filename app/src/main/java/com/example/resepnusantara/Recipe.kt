package com.example.resepnusantara.model

data class Recipe(
    val name: String,
    val category: String,
    val imageUri: String? = null,
    var isFavorite: Boolean = false,
    val ingredients: String? = null,
    val steps: String? = null
)
