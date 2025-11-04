package com.example.resepnusantara

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AccountActivity : AppCompatActivity() {

    private lateinit var sharedPref: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_account)

        // SharedPreferences buat ambil nama & meta user
        sharedPref = getSharedPreferences("UserData", MODE_PRIVATE)

        val tvName = findViewById<TextView>(R.id.tvUserName)
        val tvMeta = findViewById<TextView>(R.id.tvUserMeta)
        val avatar = findViewById<ImageView>(R.id.avatarImage)

        val savedName = sharedPref.getString("name", "Steven22")
        val savedEmail = sharedPref.getString("email", "user@example.com")
        val savedId = sharedPref.getString("user_id", "@cook_00000")
        tvMeta.text = savedId

        tvName.text = savedName


        // Ambil semua menu item dari XML
        val itemProfile = findViewById<LinearLayout>(R.id.itemProfile)
        val itemSettings = findViewById<LinearLayout>(R.id.itemSettings)
        val itemFavorites = findViewById<LinearLayout>(R.id.itemFavorites)
        val itemFaq = findViewById<LinearLayout>(R.id.itemFaq)

        // === Menu Profil ===
        itemProfile.setOnClickListener {
            try {
                startActivity(Intent(this, ProfileActivity::class.java))
            } catch (e: Exception) {
                Toast.makeText(this, "ProfileActivity belum dibuat", Toast.LENGTH_SHORT).show()
            }
        }

        // === Menu Pengaturan ===
        itemSettings.setOnClickListener {
            try {
                val intent = Intent(this, SettingsActivity::class.java)
                startActivity(intent)
            } catch (e: Exception) {
            }
        }

        // === Menu Favorit ===
        itemFavorites.setOnClickListener {
            try {
                val intent = Intent(this, FavoriteActivity::class.java)
                startActivity(intent)
            } catch (e: Exception) {
            }
        }

        // === Menu FAQ ===
        itemFaq.setOnClickListener {
            try {
                val intent = Intent(this, FaqActivity::class.java)
                startActivity(intent)
            } catch (e: Exception) {

            }
        }

        // === Klik Foto Profil (opsional) ===
        avatar.setOnClickListener {
            Toast.makeText(this, "Klik foto profil — nanti bisa diarahkan ke edit profile", Toast.LENGTH_SHORT).show()
        }
    }
}
