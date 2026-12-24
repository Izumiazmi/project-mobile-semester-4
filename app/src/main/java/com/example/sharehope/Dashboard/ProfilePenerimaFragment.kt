package com.example.sharehope.dashboard

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.sharehope.R
import com.example.sharehope.databinding.FragmentProfilePenerimaBinding
import com.example.sharehope.halamanLogin.LoginActivity
import com.example.sharehope.model.UserRepository

class ProfilePenerimaFragment : Fragment() {
    private var _binding: FragmentProfilePenerimaBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfilePenerimaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        displayPantiData()

        binding.apply {
            btnEditProfilePenerima.setOnClickListener {
                val intent = Intent(activity, EditProfilePenerimaActivity::class.java)
                startActivity(intent)
            }

            btnLogoutPenerima.setOnClickListener {
                UserRepository.logout()
                val intent = Intent(activity, LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                activity?.finish()
                Toast.makeText(context, "Berhasil keluar", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        displayPantiData()
    }

    private fun displayPantiData() {
        val user = UserRepository.getCurrentUser()
        user?.let {
            binding.tvProfileNamePenerima.text = it.name
            binding.tvProfileEmailPenerima.text = it.email
            
            if (it.photoUri.isNotEmpty()) {
                Glide.with(this)
                    .load(Uri.parse(it.photoUri))
                    .placeholder(R.drawable.ic_menu_gallery)
                    .into(binding.ivProfilePicturePenerima)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
