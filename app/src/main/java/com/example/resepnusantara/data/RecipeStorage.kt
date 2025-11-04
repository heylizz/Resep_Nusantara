package com.example.resepnusantara.data

import android.content.Context
import com.example.resepnusantara.model.Recipe
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object RecipeStorage {
    private const val PREF_NAME = "recipes_pref"
    private const val KEY_RECIPES = "recipes"
    private const val KEY_FAVORITES = "favorites"
    private val gson = Gson()

    // Simpan satu resep
    fun saveRecipe(context: Context, recipe: Recipe) {
        val recipes = loadRecipes(context).toMutableList()
        recipes.add(recipe)
        saveRecipes(context, recipes)
    }

    // Simpan list resep (internal)
    private fun saveRecipes(context: Context, recipes: List<Recipe>) {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = gson.toJson(recipes)
        sharedPref.edit().putString(KEY_RECIPES, json).apply()
    }

    // Ambil semua resep
    fun loadRecipes(context: Context): List<Recipe> {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = sharedPref.getString(KEY_RECIPES, null)
        return if (!json.isNullOrEmpty()) {
            val type = object : TypeToken<List<Recipe>>() {}.type
            gson.fromJson(json, type)
        } else {
            emptyList()
        }
    }

    // Favorit disimpan sebagai set id (kalau pakai id).
    // Kalau kamu belum pake id, bisa simpan nama unik atau indeks — sesuaikan nanti.
    fun saveFavorite(context: Context, recipeName: String) {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val favSet = sharedPref.getStringSet(KEY_FAVORITES, mutableSetOf())!!.toMutableSet()
        favSet.add(recipeName)
        sharedPref.edit().putStringSet(KEY_FAVORITES, favSet).apply()
    }

    fun removeFavorite(context: Context, recipeName: String) {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val favSet = sharedPref.getStringSet(KEY_FAVORITES, mutableSetOf())!!.toMutableSet()
        favSet.remove(recipeName)
        sharedPref.edit().putStringSet(KEY_FAVORITES, favSet).apply()
    }

    fun loadFavorites(context: Context): Set<String> {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return sharedPref.getStringSet(KEY_FAVORITES, emptySet()) ?: emptySet()
    }
}
