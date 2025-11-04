package com.example.resepnusantara

import android.content.Context
import android.content.SharedPreferences
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.resepnusantara.model.Recipe
import org.json.JSONArray
import org.json.JSONObject

class RecipeAdapter(
    private val context: Context,
    private val recipes: MutableList<Recipe>,
    private val onItemClick: (Recipe) -> Unit
) : RecyclerView.Adapter<RecipeAdapter.ViewHolder>() {

    private val sharedPref: SharedPreferences =
        context.getSharedPreferences("Favorites", Context.MODE_PRIVATE)

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgRecipe: ImageView = view.findViewById(R.id.imgRecipe)
        val tvName: TextView = view.findViewById(R.id.tvName)
        val imgFavorite: ImageView = view.findViewById(R.id.imgFavorite)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_recipe, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val recipe = recipes[position]
        holder.tvName.text = recipe.name

        // Gambar resep
        if (!recipe.imageUri.isNullOrEmpty()) {
            Glide.with(context)
                .load(Uri.parse(recipe.imageUri))
                .placeholder(R.drawable.placeholder_food)
                .error(R.drawable.placeholder_food)
                .centerCrop()
                .into(holder.imgRecipe)
        } else {
            holder.imgRecipe.setImageResource(R.drawable.placeholder_food)
        }

        // Cek status favorit
        val jsonString = sharedPref.getString("favorite_json", "[]")
        val favoritesArray = JSONArray(jsonString)
        var isFavorite = false
        for (i in 0 until favoritesArray.length()) {
            val obj = favoritesArray.getJSONObject(i)
            if (obj.getString("name") == recipe.name) {
                isFavorite = true
                break
            }
        }

        holder.imgFavorite.setImageResource(
            if (isFavorite) R.drawable.love_filled else R.drawable.love_outline
        )

        // Klik tombol love (simpan / hapus favorit)
        holder.imgFavorite.setOnClickListener {
            val updatedArray = JSONArray()
            var found = false

            for (i in 0 until favoritesArray.length()) {
                val obj = favoritesArray.getJSONObject(i)
                if (obj.getString("name") != recipe.name) {
                    updatedArray.put(obj)
                } else {
                    found = true
                }
            }

            if (!found) {
                val obj = JSONObject().apply {
                    put("name", recipe.name)
                    put("imageUri", recipe.imageUri)
                    put("ingredients", recipe.ingredients)
                    put("steps", recipe.steps)
                }
                updatedArray.put(obj)
            }

            sharedPref.edit().putString("favorite_json", updatedArray.toString()).apply()
            notifyItemChanged(position)
        }

        // Klik item untuk buka detail
        holder.itemView.setOnClickListener {
            onItemClick(recipe)
        }
    }

    override fun getItemCount() = recipes.size
}
