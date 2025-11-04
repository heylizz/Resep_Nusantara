package com.example.resepnusantara

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.util.Log
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etEmail = findViewById<EditText>(R.id.inputEmail)
        val etPassword = findViewById<EditText>(R.id.inputPassword)
        val btnDaftar = findViewById<Button>(R.id.btnDaftar)

        val sharedPref: SharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE)

        btnDaftar.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Isi semua data terlebih dahulu", Toast.LENGTH_SHORT).show()
            } else {
                val username = email.substringBefore("@")
                val randomId = "@cook_${(10000..99999).random()}" // 🎲 ID acak 5 digit

                val editor = sharedPref.edit()
                editor.putString("email", email)
                editor.putString("password", password)
                editor.putString("name", username)
                editor.putString("user_id", randomId) // simpan ID acak
                editor.putBoolean("isLoggedIn", true)
                editor.putBoolean("fromGuest", false)
                Log.d("RegisterCheck", "User dibuat -> name=$username, id=$randomId")
                editor.apply()

                Toast.makeText(this, "Akun berhasil dibuat!", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, HomeActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                intent.putExtra("fromGuest", false)
                startActivity(intent)
                finish()
            }
        }
    }
}
