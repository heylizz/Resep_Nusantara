package com.example.resepnusantara

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private val handler = Handler(Looper.getMainLooper())
    private var currentPage = 0
    private var fabAdd: FloatingActionButton? = null

    @SuppressLint("CutPasteId")
    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val sharedPref = getSharedPreferences("UserData", MODE_PRIVATE)
        val isLoggedIn = sharedPref.getBoolean("isLoggedIn", false)
        val fromGuest = sharedPref.getBoolean("fromGuest", false)
        val savedName = sharedPref.getString("name", null)
        val savedId = sharedPref.getString("user_id", "@cook_00000")

        Log.d("HomeCheck", "onCreate() -> fromGuest=$fromGuest, isLoggedIn=$isLoggedIn, name=$savedName, id=$savedId")

        // === SAPAAN ===
        val tvGreeting = findViewById<TextView>(R.id.tvGreeting)
        tvGreeting.text = if (!isLoggedIn || savedName.isNullOrEmpty()) {
            "Halo, Chef!"
        } else {
            "Halo, $savedName!"
        }

        // === SLIDER ===
        viewPager = findViewById(R.id.viewPagerSlider)
        val images = listOf(R.drawable.nasigoreng, R.drawable.rendang)
        viewPager.adapter = SliderAdapter(images)
        autoSlide()

        // === FAVORIT ===
        val btnFavRendang = findViewById<ImageButton>(R.id.btnFavRendang)
        val btnFavNasi = findViewById<ImageButton>(R.id.btnFavNasiGoreng)
        var isFavRendang = false
        var isFavNasi = false

        btnFavRendang.setOnClickListener {
            isFavRendang = !isFavRendang
            btnFavRendang.setImageResource(
                if (isFavRendang) R.drawable.love_filled else R.drawable.love_outline
            )
            toggleFavorite("Rendang Padang", isFavRendang)
        }

        btnFavNasi.setOnClickListener {
            isFavNasi = !isFavNasi
            btnFavNasi.setImageResource(
                if (isFavNasi) R.drawable.love_filled else R.drawable.love_outline
            )
            toggleFavorite("Nasi Goreng", isFavNasi)
        }

        // === KATEGORI ===
        val btnSarapan = findViewById<LinearLayout>(R.id.btnSarapan)
        val btnUtama = findViewById<LinearLayout>(R.id.btnUtama)
        val btnDessert = findViewById<LinearLayout>(R.id.btnDessert)
        val btnSnack = findViewById<LinearLayout>(R.id.btnSnack)

        btnSarapan.setOnClickListener { openCategory("Sarapan") }
        btnUtama.setOnClickListener { openCategory("Utama") }
        btnDessert.setOnClickListener { openCategory("Dessert") }
        btnSnack.setOnClickListener { openCategory("Snack") }

        // === PENCARIAN ===
        val searchInput = findViewById<EditText>(R.id.searchInput)
        searchInput.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().lowercase()
                filterRecipes(query)
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // === FAB TAMBAH ===
        fabAdd = findViewById(R.id.btnAdd)
        if (fromGuest || !isLoggedIn) {
            fabAdd?.hide()
            fabAdd?.visibility = View.GONE
        } else {
            fabAdd?.visibility = View.VISIBLE
            fabAdd?.show()
            fabAdd?.setOnClickListener {
                val intent = Intent(this, AddRecipeActivity::class.java)
                startActivity(intent)
            }
        }

        // === PROFIL ===
        val profileImage = findViewById<ImageView>(R.id.btnProfile)
        profileImage.setOnClickListener {
            val intent = if (fromGuest || !isLoggedIn) {
                Intent(this, LoginActivity::class.java)
            } else {
                Intent(this, AccountActivity::class.java)
            }
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        val sharedPref = getSharedPreferences("UserData", MODE_PRIVATE)
        val isLoggedIn = sharedPref.getBoolean("isLoggedIn", false)
        val fromGuest = sharedPref.getBoolean("fromGuest", false)
        val name = sharedPref.getString("name", null)
        val id = sharedPref.getString("user_id", "@cook_00000")
        val tvGreeting = findViewById<TextView>(R.id.tvGreeting)

        tvGreeting.text = if (!isLoggedIn || name.isNullOrEmpty()) {
            "Halo, Chef!"
        } else {
            "Halo, $name!"
        }

        Log.d("HomeCheck", "onResume() -> isLoggedIn=$isLoggedIn, fromGuest=$fromGuest, name=$name, id=$id")

        if (fromGuest || !isLoggedIn) {
            fabAdd?.hide()
            fabAdd?.visibility = View.GONE
        } else {
            fabAdd?.visibility = View.VISIBLE
            fabAdd?.show()
        }
    }

    // === AUTO SLIDER ===
    private fun autoSlide() {
        val runnable = object : Runnable {
            override fun run() {
                if (viewPager.adapter != null) {
                    currentPage = (currentPage + 1) % (viewPager.adapter?.itemCount ?: 1)
                    viewPager.setCurrentItem(currentPage, true)
                    handler.postDelayed(this, 3500)
                }
            }
        }
        handler.postDelayed(runnable, 3500)
    }

    // === SIMPAN FAVORIT ===
    private fun toggleFavorite(recipeName: String, isFavorite: Boolean) {
        val sharedPref = getSharedPreferences("Favorites", MODE_PRIVATE)
        val favorites = sharedPref.getStringSet("favorite_list", mutableSetOf())?.toMutableSet() ?: mutableSetOf()

        if (isFavorite) {
            favorites.add(recipeName)
            Toast.makeText(this, "$recipeName ditambahkan ke favorit", Toast.LENGTH_SHORT).show()
        } else {
            favorites.remove(recipeName)
            Toast.makeText(this, "$recipeName dihapus dari favorit", Toast.LENGTH_SHORT).show()
        }

        sharedPref.edit().putStringSet("favorite_list", favorites).apply()
    }

    // === FILTER PENCARIAN ===
    private fun filterRecipes(query: String) {
        val nasiText = findViewById<TextView>(R.id.tvNamaMenu1)
        val rendangText = findViewById<TextView>(R.id.tvNamaMenu2)
        val nasiCard = findViewById<FrameLayout>(R.id.cardNasiGoreng)
        val rendangCard = findViewById<FrameLayout>(R.id.cardRendang)

        nasiCard.visibility = if (nasiText.text.toString().lowercase().contains(query)) View.VISIBLE else View.GONE
        rendangCard.visibility = if (rendangText.text.toString().lowercase().contains(query)) View.VISIBLE else View.GONE
    }

    // === BUKA KATEGORI ===
    private fun openCategory(category: String) {
        val intent = Intent(this, CategoryActivity::class.java)
        intent.putExtra("category", category)
        startActivity(intent)
    }
}
