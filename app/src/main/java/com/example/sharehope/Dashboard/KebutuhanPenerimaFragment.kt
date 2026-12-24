package com.example.sharehope.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sharehope.databinding.FragmentKebutuhanPenerimaBinding
import com.example.sharehope.model.DataRepository
import com.example.sharehope.model.Kebutuhan

class KebutuhanPenerimaFragment : Fragment() {
    private var _binding: FragmentKebutuhanPenerimaBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: KebutuhanPenerimaAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentKebutuhanPenerimaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()

        binding.fabAddKebutuhan.setOnClickListener {
            val intent = Intent(activity, AddEditKebutuhanActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh data dari repository saat kembali ke halaman ini
        val list = DataRepository.getAllKebutuhan().toMutableList()
        adapter.updateData(list)
    }

    private fun setupRecyclerView() {
        // Ambil data kebutuhan dari repository
        val listKebutuhan = DataRepository.getAllKebutuhan().toMutableList()
        
        adapter = KebutuhanPenerimaAdapter(listKebutuhan)
        binding.rvKebutuhanPenerima.apply {
            layoutManager = LinearLayoutManager(context)
            this.adapter = this@KebutuhanPenerimaFragment.adapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
