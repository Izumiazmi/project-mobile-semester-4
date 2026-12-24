package com.example.sharehope.halamanAwal

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.sharehope.R
import com.example.sharehope.halamanLogin.LoginActivity

class RoleSelectionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // PERBAIKAN: Pastikan menggunakan layout role selection, bukan login
        setContentView(R.layout.activity_role_selection)

        // Status Bar Clean Look
        window.statusBarColor = androidx.core.content.ContextCompat.getColor(this, R.color.bg_creamy_white)
        androidx.core.view.WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = true
        }

        val cardDonatur = findViewById<View>(R.id.cardDonatur)
        val cardPenerima = findViewById<View>(R.id.cardPenerima)

        cardDonatur.setOnClickListener {
            pindahKeLogin("donatur")
        }

        cardPenerima.setOnClickListener {
            pindahKeLogin("penerima")
        }
    }

    private fun pindahKeLogin(role: String) {
        val intent = Intent(this, LoginActivity::class.java)
        intent.putExtra("EXTRA_ROLE", role)
        startActivity(intent)
    }
}
