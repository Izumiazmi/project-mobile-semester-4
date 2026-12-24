package com.example.sharehope.dashboard

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.sharehope.databinding.ActivityFormDonasiBinding
import com.example.sharehope.model.DataRepository
import com.example.sharehope.model.Donasi
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class FormDonasiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFormDonasiBinding
    private var imageUri: Uri? = null

    private val getContent = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            imageUri = it
            binding.ivFotoBarang.setImageURI(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFormDonasiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val judulKampanye = intent.getStringExtra("EXTRA_JUDUL_KAMPANYE") ?: "Kampanye Umum"
        val isEditMode = intent.getBooleanExtra("EXTRA_EDIT_MODE", false)
        val donasiId = intent.getStringExtra("EXTRA_ID")
        
        if (isEditMode) {
            val oldNama = intent.getStringExtra("EXTRA_NAMA_BARANG")
            val oldJumlah = intent.getStringExtra("EXTRA_JUMLAH")
            binding.etNamaBarang.setText(oldNama)
            binding.etJumlah.setText(oldJumlah)
            binding.btnKirimDonasi.text = "Simpan Perubahan"
            binding.toolbarFormDonasi.title = "Ubah Donasi"
        }

        binding.apply {
            toolbarFormDonasi.setNavigationOnClickListener { finish() }

            btnUploadFoto.setOnClickListener {
                getContent.launch("image/*")
            }

            btnKirimDonasi.setOnClickListener {
                val namaBarang = etNamaBarang.text.toString()
                val jumlah = etJumlah.text.toString()

                if (namaBarang.isNotEmpty() && jumlah.isNotEmpty()) {
                    
                    if (isEditMode && donasiId != null) {
                        // LOGIKA UPDATE DATA
                        val updatedDonasi = Donasi(
                            id = donasiId,
                            judulKebutuhan = judulKampanye,
                            namaBarang = namaBarang,
                            jumlah = jumlah,
                            fotoBarangUrl = imageUri?.toString() ?: "", // Gunakan yang baru jika ada
                            status = "Diajukan",
                            tanggal = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
                        )
                        DataRepository.updateDonasi(updatedDonasi)
                    } else {
                        // LOGIKA TAMBAH DATA BARU
                        val newDonasi = Donasi(
                            id = UUID.randomUUID().toString(),
                            judulKebutuhan = judulKampanye,
                            namaBarang = namaBarang,
                            jumlah = jumlah,
                            fotoBarangUrl = imageUri?.toString() ?: "",
                            status = "Diajukan",
                            tanggal = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
                        )
                        DataRepository.addDonasi(newDonasi)
                    }

                    // Pindah ke Success Screen
                    val intent = Intent(this@FormDonasiActivity, SuccessActivity::class.java).apply {
                        if (isEditMode) {
                            putExtra("EXTRA_TITLE", "Perubahan Disimpan!")
                            putExtra("EXTRA_MESSAGE", "Data donasi Anda berhasil diperbarui.")
                        } else {
                            putExtra("EXTRA_TITLE", "Donasi Terkirim!")
                            putExtra("EXTRA_MESSAGE", "Terima kasih! Ajuan donasi Anda sudah tercatat di riwayat.")
                        }
                    }
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this@FormDonasiActivity, "Harap lengkapi nama barang dan jumlah", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
