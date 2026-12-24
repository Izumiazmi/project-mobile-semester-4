package com.example.sharehope.halamanLogin

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.sharehope.R
import com.example.sharehope.dashboard.DashboardDonaturActivity
import com.example.sharehope.dashboard.DashboardPenerimaActivity
import com.example.sharehope.model.UserRepository

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        window.statusBarColor = androidx.core.content.ContextCompat.getColor(this, R.color.bg_creamy_white)
        androidx.core.view.WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = true
        }

        val roleTerpilih = intent.getStringExtra("EXTRA_ROLE") ?: "donatur"

        val tvDaftar = findViewById<TextView>(R.id.tvDaftar)
        val btnLogin = findViewById<Button>(R.id.btnMasuk)

        btnLogin.setOnClickListener {
            // Inisialisasi data user di Repository
            UserRepository.login(roleTerpilih)

            if (roleTerpilih == "donatur") {
                startActivity(Intent(this, DashboardDonaturActivity::class.java))
            } else {
                startActivity(Intent(this, DashboardPenerimaActivity::class.java))
            }
            finish()
        }

        tvDaftar.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            intent.putExtra("EXTRA_ROLE", roleTerpilih)
            startActivity(intent)
        }
    }
}
