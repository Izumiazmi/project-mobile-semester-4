package com.example.sharehope.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.sharehope.databinding.ActivityDetailDonasiBinding
import com.example.sharehope.model.DataRepository

class DetailDonasiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailDonasiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailDonasiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val id = intent.getStringExtra("EXTRA_ID") ?: ""
        val namaBarang = intent.getStringExtra("EXTRA_NAMA_BARANG")
        val target = intent.getStringExtra("EXTRA_TARGET")
        val status = intent.getStringExtra("EXTRA_STATUS")
        val tanggal = intent.getStringExtra("EXTRA_TANGGAL")
        val jumlah = intent.getStringExtra("EXTRA_JUMLAH")
        val fotoUrl = intent.getStringExtra("EXTRA_FOTO")

        binding.apply {
            tvDetailDonasiNamaBarang.text = namaBarang
            tvDetailDonasiTarget.text = "Untuk: $target"
            tvDetailDonasiStatus.text = status
            tvDetailDonasiTanggal.text = ": $tanggal"
            tvDetailDonasiJumlah.text = ": $jumlah"

            Glide.with(this@DetailDonasiActivity)
                .load(fotoUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(ivDetailDonasiFoto)

            // Logika Visibilitas Tombol
            when (status) {
                "Diajukan" -> {
                    layoutActionDiajukan.visibility = View.VISIBLE
                    btnKirimBarang.visibility = View.GONE
                }
                "Diterima" -> {
                    layoutActionDiajukan.visibility = View.GONE
                    btnKirimBarang.visibility = View.VISIBLE
                }
                else -> {
                    layoutActionDiajukan.visibility = View.GONE
                    btnKirimBarang.visibility = View.GONE
                }
            }

            // Aksi Konfirmasi Pengiriman -> UPDATE STATUS DI REPOSITORY
            btnKirimBarang.setOnClickListener {
                DataRepository.updateDonasiStatus(id, "Dikirim")
                val intent = Intent(this@DetailDonasiActivity, SuccessActivity::class.java).apply {
                    putExtra("EXTRA_TITLE", "Barang Dikirim!")
                    putExtra("EXTRA_MESSAGE", "Terima kasih! Kabari penerima jika barang sudah dalam perjalanan.")
                }
                startActivity(intent)
                finish()
            }

            btnEditDonasi.setOnClickListener {
                val intent = Intent(this@DetailDonasiActivity, FormDonasiActivity::class.java).apply {
                    putExtra("EXTRA_EDIT_MODE", true)
                    putExtra("EXTRA_ID", id)
                    putExtra("EXTRA_NAMA_BARANG", namaBarang)
                    putExtra("EXTRA_JUMLAH", jumlah)
                }
                startActivity(intent)
            }

            btnBatalkanDonasi.setOnClickListener {
                DataRepository.deleteDonasi(id)
                Toast.makeText(this@DetailDonasiActivity, "Ajuan donasi telah dibatalkan", Toast.LENGTH_SHORT).show()
                finish()
            }

            toolbar.setNavigationOnClickListener { finish() }
        }
    }
}
