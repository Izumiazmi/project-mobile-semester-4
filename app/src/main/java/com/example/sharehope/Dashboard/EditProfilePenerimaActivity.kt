package com.example.sharehope.dashboard

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.sharehope.databinding.ActivityEditProfilePenerimaBinding

class EditProfilePenerimaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditProfilePenerimaBinding
    private var imageUri: Uri? = null

    private val getContent = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            imageUri = it
            binding.ivEditProfilePicturePenerima.setImageURI(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditProfilePenerimaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            toolbar.setNavigationOnClickListener {
                finish()
            }

            fabChangePhotoPenerima.setOnClickListener {
                getContent.launch("image/*")
            }

            btnSaveProfilePenerima.setOnClickListener {
                val name = etEditNamePenerima.text.toString()
                val email = etEditEmailPenerima.text.toString()
                val address = etEditAddressPenerima.text.toString()

                if (name.isNotEmpty() && email.isNotEmpty() && address.isNotEmpty()) {
                    val intent = Intent(this@EditProfilePenerimaActivity, SuccessActivity::class.java).apply {
                        putExtra("EXTRA_TITLE", "Profil Diperbarui!")
                        putExtra("EXTRA_MESSAGE", "Data lembaga panti Anda berhasil disimpan.")
                    }
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this@EditProfilePenerimaActivity, "Harap lengkapi semua data", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
