package com.example.sharehope.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sharehope.databinding.FragmentDonasiMasukBinding
import com.example.sharehope.model.DataRepository

class DonasiMasukFragment : Fragment() {
    private var _binding: FragmentDonasiMasukBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDonasiMasukBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onResume() {
        super.onResume()
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        // Mengambil data donasi asli dari repository
        val listDonasi = DataRepository.getAllDonasi()
        
        if (listDonasi.isEmpty()) {
            binding.rvDonasiMasuk.visibility = View.GONE
            // Tampilkan pesan kosong jika perlu
        } else {
            binding.rvDonasiMasuk.visibility = View.VISIBLE
            val adapter = DonasiMasukAdapter(listDonasi)
            binding.rvDonasiMasuk.apply {
                layoutManager = LinearLayoutManager(context)
                this.adapter = adapter
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
