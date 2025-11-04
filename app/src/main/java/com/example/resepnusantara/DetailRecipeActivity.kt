package com.example.resepnusantara

import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailRecipeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_recipe)

        val name = intent.getStringExtra("recipeName") ?: "Tanpa Nama"
        val imageUri = intent.getStringExtra("recipeImage")
        val ingredients = intent.getStringExtra("recipeIngredients") ?: "-"
        val steps = intent.getStringExtra("recipeSteps") ?: "-"

        val tvName = findViewById<TextView>(R.id.tvName)
        val tvIngredients = findViewById<TextView>(R.id.tvIngredients)
        val tvSteps = findViewById<TextView>(R.id.tvSteps)
        val imgRecipe = findViewById<ImageView>(R.id.imgRecipe)

        tvName.text = name
        tvIngredients.text = ingredients
        tvSteps.text = steps

        if (!imageUri.isNullOrEmpty()) {
            imgRecipe.setImageURI(Uri.parse(imageUri))
        } else {
            imgRecipe.setImageResource(R.drawable.placeholder_food)
        }
    }
}
