package com.example.sharehope.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.sharehope.R
import com.example.sharehope.databinding.FragmentHomePenerimaBinding
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomePenerimaFragment : Fragment() {
    private var _binding: FragmentHomePenerimaBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomePenerimaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Ambil referensi BottomNav dari Activity
        val bottomNav = activity?.findViewById<BottomNavigationView>(R.id.bottomNavPenerima)

        // Klik kartu Kebutuhan Aktif
        binding.cardKebutuhanAktif.setOnClickListener {
            bottomNav?.selectedItemId = R.id.nav_kebutuhan
        }

        // Klik kartu Donasi Masuk
        binding.cardDonasiMasuk.setOnClickListener {
            bottomNav?.selectedItemId = R.id.nav_donasi_masuk
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
