package com.example.resepnusantara

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ChangePasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_password)

        val etOldPassword = findViewById<EditText>(R.id.etOldPassword)
        val etNewPassword = findViewById<EditText>(R.id.etNewPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnPerbarui = findViewById<Button>(R.id.btnPerbarui)

        val sharedPref: SharedPreferences = getSharedPreferences("UserData", Context.MODE_PRIVATE)
        val savedPassword = sharedPref.getString("password", null)

        btnPerbarui.setOnClickListener {
            val oldPass = etOldPassword.text.toString().trim()
            val newPass = etNewPassword.text.toString().trim()
            val confirmPass = etConfirmPassword.text.toString().trim()

            when {
                oldPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty() -> {
                    Toast.makeText(this, "Semua kolom harus diisi", Toast.LENGTH_SHORT).show()
                }
                oldPass != savedPassword -> {
                    Toast.makeText(this, "Password lama salah", Toast.LENGTH_SHORT).show()
                }
                newPass != confirmPass -> {
                    Toast.makeText(this, "Password baru tidak sama", Toast.LENGTH_SHORT).show()
                }
                newPass.length < 6 -> {
                    Toast.makeText(this, "Password minimal 6 karakter", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    // Simpan password baru
                    sharedPref.edit().putString("password", newPass).apply()
                    Toast.makeText(this, "Password berhasil diperbarui", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}
