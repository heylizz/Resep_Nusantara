package com.example.resepnusantara

import android.content.Context
import android.content.SharedPreferences

class PrefManager(context: Context) {
    private val PREFS = "resep_prefs"
    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    companion object {
        private const val KEY_EMAIL = "key_email"
        private const val KEY_PASSWORD = "key_password"
        private const val KEY_NAME = "key_name"
        private const val KEY_LOGGED_IN = "key_logged_in"
    }

    fun saveUser(name: String, email: String, password: String) {
        prefs.edit()
            .putString(KEY_NAME, name)
            .putString(KEY_EMAIL, email)
            .putString(KEY_PASSWORD, password) // jangan pakai ini di produksi (plain pw)
            .apply()
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean(KEY_LOGGED_IN, false)

    fun setLoggedIn(v: Boolean) {
        prefs.edit().putBoolean(KEY_LOGGED_IN, v).apply()
    }

    fun getSavedEmail(): String? = prefs.getString(KEY_EMAIL, null)
    fun getSavedPassword(): String? = prefs.getString(KEY_PASSWORD, null)
    fun getName(): String? = prefs.getString(KEY_NAME, null)

    fun clear() {
        prefs.edit().clear().apply()
    }
}
