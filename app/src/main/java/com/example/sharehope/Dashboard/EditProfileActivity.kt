package com.example.sharehope.dashboard

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.sharehope.R
import com.example.sharehope.databinding.ActivityEditProfileBinding
import com.example.sharehope.model.UserRepository

class EditProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditProfileBinding
    private var imageUri: Uri? = null

    private val getContent = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            imageUri = it
            binding.ivEditProfilePicture.setImageURI(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Muat data user yang sedang login
        loadCurrentUserData()

        binding.apply {
            toolbar.setNavigationOnClickListener { finish() }

            fabChangePhoto.setOnClickListener {
                getContent.launch("image/*")
            }

            btnSaveProfile.setOnClickListener {
                val name = etEditName.text.toString()
                val email = etEditEmail.text.toString()
                val phone = etEditPhone.text.toString()

                if (name.isNotEmpty() && email.isNotEmpty()) {
                    // 2. Simpan perubahan ke Repository
                    UserRepository.updateProfile(
                        name = name,
                        email = email,
                        phone = phone,
                        photoUri = imageUri?.toString() ?: UserRepository.getCurrentUser()?.photoUri ?: ""
                    )

                    val intent = Intent(this@EditProfileActivity, SuccessActivity::class.java).apply {
                        putExtra("EXTRA_TITLE", "Profil Diperbarui!")
                        putExtra("EXTRA_MESSAGE", "Data profil Anda berhasil disimpan.")
                    }
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this@EditProfileActivity, "Nama dan Email tidak boleh kosong", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun loadCurrentUserData() {
        val user = UserRepository.getCurrentUser()
        user?.let {
            binding.apply {
                etEditName.setText(it.name)
                etEditEmail.setText(it.email)
                etEditPhone.setText(it.phone)
                
                if (it.photoUri.isNotEmpty()) {
                    Glide.with(this@EditProfileActivity)
                        .load(Uri.parse(it.photoUri))
                        .placeholder(R.drawable.ic_menu_gallery)
                        .into(ivEditProfilePicture)
                }
            }
        }
    }
}
