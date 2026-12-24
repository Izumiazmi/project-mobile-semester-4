package com.example.sharehope.halamanLogin

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.sharehope.R

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        window.statusBarColor = androidx.core.content.ContextCompat.getColor(this, R.color.bg_creamy_white)
        androidx.core.view.WindowCompat.getInsetsController(window, window.decorView).apply {
            isAppearanceLightStatusBars = true
        }

        val role = intent.getStringExtra("EXTRA_ROLE")

        val layoutKhususPanti = findViewById<LinearLayout>(R.id.layoutKhususPanti)
        val tvSubJudulRegister = findViewById<TextView>(R.id.tvSubJudulRegister)
        val tvMasuk = findViewById<TextView>(R.id.tvMasuk)
        val btnDaftar = findViewById<Button>(R.id.btnDaftar)

        if (role == "penerima") {
            layoutKhususPanti.visibility = View.VISIBLE
            tvSubJudulRegister.text = "Daftar sebagai Lembaga Panti/Penerima"
        } else {
            layoutKhususPanti.visibility = View.GONE
            tvSubJudulRegister.text = "Daftar sebagai Donatur ShareHope"
        }

        btnDaftar.setOnClickListener {
            // Simulasi Registrasi Berhasil
            Toast.makeText(this, "Registrasi Berhasil! Silakan Masuk", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            intent.putExtra("EXTRA_ROLE", role)
            startActivity(intent)
            finish()
        }

        tvMasuk.setOnClickListener {
            finish()
        }
    }
}
