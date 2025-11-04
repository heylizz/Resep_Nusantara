package com.example.resepnusantara

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.material.switchmaterial.SwitchMaterial
import android.widget.Toast

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        // ======== Cek dan terapkan mode sebelum layout muncul ========
        val sharedPref = getSharedPreferences("AppSettings", MODE_PRIVATE)
        val isDarkMode = sharedPref.getBoolean("darkMode", false)
        AppCompatDelegate.setDefaultNightMode(
            if (isDarkMode) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // ======== Inisialisasi View ========
        val tvChangePassword = findViewById<TextView>(R.id.tvChangePassword)
        val tvVersion = findViewById<TextView>(R.id.tvVersion)
        val switchDark = findViewById<SwitchMaterial>(R.id.switchDarkMode)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // ======== Mode Gelap ========
        switchDark.isChecked = isDarkMode
        switchDark.setOnCheckedChangeListener { _, isChecked ->
            val editor = sharedPref.edit()
            editor.putBoolean("darkMode", isChecked)
            editor.apply()

            // Ubah mode dan langsung terapkan
            AppCompatDelegate.setDefaultNightMode(
                if (isChecked) AppCompatDelegate.MODE_NIGHT_YES
                else AppCompatDelegate.MODE_NIGHT_NO
            )

            // Tambahkan efek fade dan reload activity agar langsung berubah
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            recreate()
        }

        // ======== Versi Aplikasi ========
        try {
            val versionName = packageManager.getPackageInfo(packageName, 0).versionName
            tvVersion.text = "Versi Aplikasi: $versionName"
        } catch (e: Exception) {
            tvVersion.text = "Versi Aplikasi: 1.0"
        }

        // ======== Ganti Password ========
        tvChangePassword.setOnClickListener {
            startActivity(Intent(this, ChangePasswordActivity::class.java))
        }

        // ======== Logout ========
        btnLogout.setOnClickListener {
            val userPref = getSharedPreferences("UserData", MODE_PRIVATE)
            userPref.edit().clear().apply()

            val intent = Intent(this, WelcomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}
