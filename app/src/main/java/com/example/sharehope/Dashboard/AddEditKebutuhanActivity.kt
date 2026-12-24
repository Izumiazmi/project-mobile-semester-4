package com.example.sharehope.dashboard

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.sharehope.databinding.ActivityAddEditKebutuhanBinding
import com.example.sharehope.model.DataRepository
import com.example.sharehope.model.Kebutuhan
import com.example.sharehope.model.UserRepository
import java.util.UUID

class AddEditKebutuhanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditKebutuhanBinding
    private var imageUri: Uri? = null
    private var isEditMode = false
    private var kebutuhanId: String? = null

    private val getContent = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            imageUri = it
            binding.ivFotoKebutuhanBaru.setImageURI(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditKebutuhanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupKategoriDropdown()

        // Ambil data user login (Panti)
        val currentUser = UserRepository.getCurrentUser()

        isEditMode = intent.getBooleanExtra("EXTRA_EDIT_MODE", false)
        if (isEditMode) {
            kebutuhanId = intent.getStringExtra("EXTRA_ID")
            binding.apply {
                toolbar.title = "Ubah Kebutuhan"
                etJudulKebutuhan.setText(intent.getStringExtra("EXTRA_JUDUL"))
                actvKategori.setText(intent.getStringExtra("EXTRA_KATEGORI"), false)
                etDeskripsiKebutuhan.setText(intent.getStringExtra("EXTRA_DESKRIPSI"))
                btnSimpanKebutuhan.text = "Simpan Perubahan"
            }
        }

        binding.apply {
            toolbar.setNavigationOnClickListener { finish() }

            btnPilihFotoKebutuhan.setOnClickListener { getContent.launch("image/*") }

            btnSimpanKebutuhan.setOnClickListener {
                val judul = etJudulKebutuhan.text.toString()
                val kategori = actvKategori.text.toString()
                val deskripsi = etDeskripsiKebutuhan.text.toString()

                if (judul.isNotEmpty() && kategori.isNotEmpty() && deskripsi.isNotEmpty()) {
                    val pantiName = currentUser?.name ?: "Panti Asuhan"
                    
                    if (isEditMode) {
                        val updated = Kebutuhan(
                            id = kebutuhanId!!,
                            namaPenerima = pantiName,
                            judulKebutuhan = judul,
                            deskripsi = deskripsi,
                            kategori = kategori,
                            fotoUrl = imageUri?.toString() ?: intent.getStringExtra("EXTRA_FOTO") ?: "",
                            status = "Aktif"
                        )
                        DataRepository.updateKebutuhan(updated)
                    } else {
                        val newKebutuhan = Kebutuhan(
                            id = UUID.randomUUID().toString(),
                            namaPenerima = pantiName,
                            judulKebutuhan = judul,
                            deskripsi = deskripsi,
                            kategori = kategori,
                            fotoUrl = imageUri?.toString() ?: "",
                            status = "Aktif"
                        )
                        DataRepository.addKebutuhan(newKebutuhan)
                    }

                    val intent = Intent(this@AddEditKebutuhanActivity, SuccessActivity::class.java).apply {
                        putExtra("EXTRA_TITLE", if (isEditMode) "Kebutuhan Diubah" else "Kebutuhan Ditambahkan")
                        putExtra("EXTRA_MESSAGE", "Data kebutuhan panti Anda berhasil diperbarui di sistem.")
                    }
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this@AddEditKebutuhanActivity, "Harap lengkapi semua data", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun setupKategoriDropdown() {
        val kategoriList = listOf("Sembako", "Pakaian", "Pendidikan", "Kesehatan", "Urgent")
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, kategoriList)
        binding.actvKategori.setAdapter(adapter)
    }
}
