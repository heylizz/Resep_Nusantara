package com.example.resepnusantara

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.resepnusantara.data.RecipeStorage
import com.example.resepnusantara.model.Recipe

class CategoryActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: RecipeAdapter
    private var category: String = ""
    private var recipeList = mutableListOf<Recipe>()

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)

        recyclerView = findViewById(R.id.recyclerRecipes)
        recyclerView.layoutManager = GridLayoutManager(this, 2)

        // Ambil kategori dari intent
        category = intent.getStringExtra("category") ?: "Sarapan"
        findViewById<TextView>(R.id.tvHeader).text = "DAFTAR MENU $category".uppercase()

        // Ambil semua resep dari storage
        val allRecipes = RecipeStorage.loadRecipes(this)
        recipeList = allRecipes.filter {
            it.category.equals(category, ignoreCase = true)
        }.toMutableList()

        // Pasang adapter (cukup pakai onItemClick aja)
        adapter = RecipeAdapter(this, recipeList) { recipe ->
            val intent = Intent(this, DetailRecipeActivity::class.java)
            intent.putExtra("recipeName", recipe.name)
            intent.putExtra("recipeImage", recipe.imageUri)
            intent.putExtra("recipeIngredients", recipe.ingredients)
            intent.putExtra("recipeSteps", recipe.steps)
            startActivity(intent)
        }

        recyclerView.adapter = adapter
    }
}
