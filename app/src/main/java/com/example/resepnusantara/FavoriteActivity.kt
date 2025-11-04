package com.example.resepnusantara

import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import org.json.JSONArray

class FavoriteActivity : AppCompatActivity() {

    private lateinit var container: LinearLayout
    private lateinit var sharedPref: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorite)

        container = findViewById(R.id.containerFavorite)
        sharedPref = getSharedPreferences("Favorites", MODE_PRIVATE)

        showFavorites()
    }

    private fun showFavorites() {
        container.removeAllViews()
        val jsonString = sharedPref.getString("favorite_json", "[]")
        val favoritesArray = JSONArray(jsonString)

        for (i in 0 until favoritesArray.length()) {
            val obj = favoritesArray.getJSONObject(i)
            val foodName = obj.getString("name")
            val imageUri = obj.optString("imageUri", "")
            val ingredients = obj.optString("ingredients", "-")
            val steps = obj.optString("steps", "-")

            val itemView = layoutInflater.inflate(R.layout.item_favorite, container, false)
            val tvFoodName = itemView.findViewById<TextView>(R.id.tvFoodName)
            val imgFood = itemView.findViewById<ImageView>(R.id.imgFood)
            val iconFavorite = itemView.findViewById<ImageView>(R.id.iconFavorite)

            tvFoodName.text = foodName

            // Gambar
            if (imageUri.isNotEmpty()) {
                Glide.with(this)
                    .load(Uri.parse(imageUri))
                    .placeholder(R.drawable.placeholder_food)
                    .centerCrop()
                    .into(imgFood)
            } else {
                imgFood.setImageResource(R.drawable.placeholder_food)
            }

            // Klik favorit untuk hapus
            iconFavorite.setOnClickListener {
                removeFromFavorites(foodName)
                container.removeView(itemView)
            }

            // ✅ Klik item untuk buka DetailRecipeActivity
            itemView.setOnClickListener {
                val intent = Intent(this, DetailRecipeActivity::class.java)
                intent.putExtra("recipeName", foodName)
                intent.putExtra("recipeImage", imageUri)
                intent.putExtra("recipeIngredients", ingredients)
                intent.putExtra("recipeSteps", steps)
                startActivity(intent)
            }

            container.addView(itemView)
        }
    }

    private fun removeFromFavorites(foodName: String) {
        val jsonString = sharedPref.getString("favorite_json", "[]")
        val favoritesArray = JSONArray(jsonString)
        val updatedArray = JSONArray()

        for (i in 0 until favoritesArray.length()) {
            val obj = favoritesArray.getJSONObject(i)
            if (obj.getString("name") != foodName) {
                updatedArray.put(obj)
            }
        }

        sharedPref.edit().putString("favorite_json", updatedArray.toString()).apply()
    }
}
