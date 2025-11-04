package com.example.resepnusantara

import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.resepnusantara.data.RecipeStorage
import com.example.resepnusantara.model.Recipe

class AddRecipeActivity : AppCompatActivity() {

    private val PICK_IMAGE_REQUEST = 1
    private var selectedImageUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_recipe)

        checkAndRequestPermissions()

        val btnClose = findViewById<ImageButton>(R.id.btnClose)
        val btnPublish = findViewById<Button>(R.id.btnPublish)
        val spinnerKategori = findViewById<Spinner>(R.id.spinnerKategori)
        val frameCamera = findViewById<FrameLayout>(R.id.frameCamera)
        val imageCamera = findViewById<ImageView>(R.id.icCamera)
        val inputJudul = findViewById<EditText>(R.id.inputJudul)
        val inputBahan = findViewById<EditText>(R.id.inputBahan)
        val inputLangkah = findViewById<EditText>(R.id.inputLangkah)

        val kategoriList = listOf("Pilih kategori", "Sarapan", "Utama", "Snack", "Dessert", "Minuman")
        spinnerKategori.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, kategoriList)

        btnClose.setOnClickListener { finish() }

        frameCamera.setOnClickListener { openGallery() }
        imageCamera.setOnClickListener { openGallery() }

        btnPublish.setOnClickListener {
            val judul = inputJudul.text.toString().trim()
            val kategori = spinnerKategori.selectedItem.toString()
            val bahan = inputBahan.text.toString().trim()
            val langkah = inputLangkah.text.toString().trim()

            if (judul.isEmpty() || kategori == "Pilih kategori") {
                Toast.makeText(this, "Judul & kategori wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val recipe = Recipe(
                name = judul,
                category = kategori,
                imageUri = selectedImageUri?.toString(),
                ingredients = bahan,
                steps = langkah
            )

            // ✅ gunakan RecipeStorage, bukan RecipeData
            RecipeStorage.saveRecipe(this, recipe)

            Toast.makeText(this, "Resep berhasil disimpan!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT)
        intent.addCategory(Intent.CATEGORY_OPENABLE)
        intent.type = "image/*"
        startActivityForResult(intent, PICK_IMAGE_REQUEST)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null) {
            selectedImageUri = data.data
            selectedImageUri?.let { uri ->
                contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
                findViewById<ImageView>(R.id.icCamera).apply {
                    setImageURI(uri)
                    setColorFilter(null)
                }
            }
        }
    }

    private fun checkAndRequestPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(android.Manifest.permission.READ_MEDIA_IMAGES)
                != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissions(arrayOf(android.Manifest.permission.READ_MEDIA_IMAGES), 100)
            }
        } else {
            if (checkSelfPermission(android.Manifest.permission.READ_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissions(arrayOf(android.Manifest.permission.READ_EXTERNAL_STORAGE), 101)
            }
        }
    }
}
