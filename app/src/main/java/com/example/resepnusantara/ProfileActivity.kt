package com.example.resepnusantara

import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.EditText
import android.widget.Toast

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etEmail = findViewById<EditText>(R.id.etEmail)

        val sharedPref: SharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE)
        val nama = sharedPref.getString("nama", null)
        val email = sharedPref.getString("email", null)

        if (nama != null && email != null) {
            etNama.setText(nama)
            etEmail.setText(email)
        } else {
            Toast.makeText(this, "Data profil tidak ditemukan", Toast.LENGTH_SHORT).show()
        }
    }
}
