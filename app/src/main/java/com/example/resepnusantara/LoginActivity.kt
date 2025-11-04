package com.example.resepnusantara

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.inputEmail)
        val etPassword = findViewById<EditText>(R.id.inputPassword)
        val btnMasuk = findViewById<Button>(R.id.btnMasuk)

        val sharedPref: SharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE)

        btnMasuk.setOnClickListener {
            val inputEmail = etEmail.text.toString().trim()
            val inputPassword = etPassword.text.toString().trim()

            val savedEmail = sharedPref.getString("email", null)
            val savedPassword = sharedPref.getString("password", null)
            val savedName = sharedPref.getString("name", "Chef")

            if (inputEmail == savedEmail && inputPassword == savedPassword) {
                // ✅ Simpan ulang semua data biar konsisten
                sharedPref.edit()
                    .putBoolean("isLoggedIn", true)
                    .putBoolean("fromGuest", false)
                    .putString("name", savedName)
                    .apply()

                Toast.makeText(this, "Login berhasil!", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, HomeActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                intent.putExtra("fromGuest", false)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Akun tidak ditemukan atau password salah", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
