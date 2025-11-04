package com.example.resepnusantara

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.resepnusantara.R

class FaqActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeUtils.applyTheme(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_faq)
    }
}
