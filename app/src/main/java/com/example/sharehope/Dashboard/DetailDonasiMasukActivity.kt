package com.example.sharehope.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.sharehope.databinding.ActivityDetailDonasiMasukBinding
import com.example.sharehope.model.DataRepository

class DetailDonasiMasukActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailDonasiMasukBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailDonasiMasukBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val id = intent.getStringExtra("EXTRA_ID") ?: ""
        val namaBarang = intent.getStringExtra("EXTRA_NAMA_BARANG")
        val status = intent.getStringExtra("EXTRA_STATUS")
        val tanggal = intent.getStringExtra("EXTRA_TANGGAL")
        val jumlah = intent.getStringExtra("EXTRA_JUMLAH")
        val fotoUrl = intent.getStringExtra("EXTRA_FOTO")

        binding.apply {
            tvDonasiMasukNamaBarang.text = namaBarang
            tvDonasiMasukStatus.text = status
            tvDonasiMasukDetail.text = "Jumlah: $jumlah\nTanggal: $tanggal"

            Glide.with(this@DetailDonasiMasukActivity)
                .load(fotoUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(ivDonasiMasukFoto)

            // Update UI berdasarkan status donasi
            when (status) {
                "Diajukan" -> {
                    layoutAksiPenerimaan.visibility = View.VISIBLE
                    btnKonfirmasiSelesai.visibility = View.GONE
                }
                "Dikirim" -> {
                    layoutAksiPenerimaan.visibility = View.GONE
                    btnKonfirmasiSelesai.visibility = View.VISIBLE
                }
                else -> {
                    layoutAksiPenerimaan.visibility = View.GONE
                    btnKonfirmasiSelesai.visibility = View.GONE
                }
            }

            // Aksi: Terima Donasi
            btnTerimaDonasi.setOnClickListener {
                DataRepository.updateDonasiStatus(id, "Diterima")
                val intent = Intent(this@DetailDonasiMasukActivity, SuccessActivity::class.java).apply {
                    putExtra("EXTRA_TITLE", "Donasi Diterima")
                    putExtra("EXTRA_MESSAGE", "Donatur akan segera mengirimkan bantuan ini.")
                }
                startActivity(intent)
                finish()
            }

            // Aksi: Barang Sampai (Selesai)
            btnKonfirmasiSelesai.setOnClickListener {
                DataRepository.updateDonasiStatus(id, "Selesai")
                val intent = Intent(this@DetailDonasiMasukActivity, SuccessActivity::class.java).apply {
                    putExtra("EXTRA_TITLE", "Donasi Selesai!")
                    putExtra("EXTRA_MESSAGE", "Terima kasih telah mengonfirmasi. Bantuan telah berhasil disalurkan.")
                }
                startActivity(intent)
                finish()
            }

            toolbar.setNavigationOnClickListener { finish() }
        }
    }
}
