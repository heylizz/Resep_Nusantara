package com.example.resepnusantara

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val btnMasuk = findViewById<Button>(R.id.btnMasuk)
        val btnDaftar = findViewById<Button>(R.id.btnDaftar)
        val btnNanti = findViewById<Button>(R.id.btnNanti) // kalau “nanti saja” tombolnya pakai Button

        // Ke halaman Login
        btnMasuk.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        // Ke halaman Register
        btnDaftar.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        btnNanti.setOnClickListener {
            val sharedPref = getSharedPreferences("UserData", MODE_PRIVATE)
            sharedPref.edit()
                .putBoolean("isLoggedIn", false) // pastikan tidak login
                .apply()

            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("fromGuest", true)
            startActivity(intent)
            finish()
        }
    }
}
