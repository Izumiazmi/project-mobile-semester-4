package com.example.sharehope.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sharehope.databinding.FragmentDonasiDonaturBinding
import com.example.sharehope.model.DataRepository

class DonasiDonaturFragment : Fragment() {
    private var _binding: FragmentDonasiDonaturBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDonasiDonaturBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onResume() {
        super.onResume()
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val listDonasi = DataRepository.getAllDonasi()
        
        if (listDonasi.isEmpty()) {
            // Tampilkan Empty State
            binding.rvDonasi.visibility = View.GONE
            binding.layoutEmptyDonasi.visibility = View.VISIBLE
        } else {
            // Tampilkan Daftar Donasi
            binding.rvDonasi.visibility = View.VISIBLE
            binding.layoutEmptyDonasi.visibility = View.GONE

            val adapter = DonasiAdapter(listDonasi)
            binding.rvDonasi.apply {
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
