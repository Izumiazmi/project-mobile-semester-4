package com.example.sharehope.dashboard

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.sharehope.databinding.ActivitySuccessBinding

class SuccessActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySuccessBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySuccessBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data pesan sukses
        val title = intent.getStringExtra("EXTRA_TITLE") ?: "Berhasil!"
        val message = intent.getStringExtra("EXTRA_MESSAGE") ?: "Aksi Anda telah berhasil diproses."

        binding.apply {
            tvSuccessTitle.text = title
            tvSuccessMessage.text = message

            btnBackToDashboard.setOnClickListener {
                val intent = Intent(this@SuccessActivity, DashboardDonaturActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            }
        }
    }
}
