package com.example.sharehope.dashboard

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.sharehope.databinding.ActivityDetailKebutuhanBinding

class DetailKebutuhanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailKebutuhanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailKebutuhanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengambil data yang dikirim dari Adapter
        val judul = intent.getStringExtra("EXTRA_JUDUL")
        val penerima = intent.getStringExtra("EXTRA_PENERIMA")
        val kategori = intent.getStringExtra("EXTRA_KATEGORI")
        val deskripsi = intent.getStringExtra("EXTRA_DESKRIPSI")
        val fotoUrl = intent.getStringExtra("EXTRA_FOTO")

        // Menampilkan data ke UI
        binding.apply {
            tvDetailJudul.text = judul
            tvDetailNamaPenerima.text = penerima
            tvDetailKategori.text = kategori
            tvDetailDeskripsi.text = deskripsi

            Glide.with(this@DetailKebutuhanActivity)
                .load(fotoUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(ivDetailFoto)

            // Tombol Back
            toolbar.setNavigationOnClickListener {
                finish()
            }

            // Fitur Share Kampanye
            ivShare.setOnClickListener {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    val shareMessage = "Ayo bantu sesama! Kampanye: $judul di $penerima membutuhkan bantuan kita. Cek di aplikasi ShareHope!"
                    putExtra(Intent.EXTRA_TEXT, shareMessage)
                }
                startActivity(Intent.createChooser(shareIntent, "Bagikan lewat"))
            }

            // Tombol Ajukan Donasi
            btnAjukanDonasi.setOnClickListener {
                val intent = Intent(this@DetailKebutuhanActivity, FormDonasiActivity::class.java)
                intent.putExtra("EXTRA_JUDUL_KAMPANYE", judul)
                startActivity(intent)
            }
        }
    }
}
