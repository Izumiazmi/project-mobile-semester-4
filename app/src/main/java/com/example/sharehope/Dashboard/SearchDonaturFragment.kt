package com.example.sharehope.dashboard

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sharehope.R
import com.example.sharehope.databinding.FragmentSearchDonaturBinding
import com.example.sharehope.model.DataRepository
import com.example.sharehope.model.Kebutuhan
import java.util.Locale

class SearchDonaturFragment : Fragment() {
    private var _binding: FragmentSearchDonaturBinding? = null
    private val binding get() = _binding!!

    private lateinit var kebutuhanAdapter: KebutuhanAdapter
    private val filteredList = mutableListOf<Kebutuhan>()
    private var currentQuery = ""
    private var currentCategory = "Semua"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSearchDonaturBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupSearch()
        setupChips()

        // TERIMA DATA DARI HOME (Jika ada)
        arguments?.getString("SEARCH_QUERY")?.let { query ->
            if (query.isNotEmpty()) {
                if (query == "Sembako" || query == "Pakaian" || query == "Urgent") {
                    currentCategory = query
                    // Set chip yang sesuai agar terpilih secara visual
                    when (query) {
                        "Sembako" -> binding.chipSembako.isChecked = true
                        "Pakaian" -> binding.chipPakaian.isChecked = true
                        "Urgent" -> binding.chipUrgent.isChecked = true
                    }
                } else {
                    currentQuery = query
                    binding.etSearchKebutuhan.setText(query)
                }
                applyFilters()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        applyFilters()
    }

    private fun setupRecyclerView() {
        kebutuhanAdapter = KebutuhanAdapter(filteredList)
        binding.rvKebutuhan.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = kebutuhanAdapter
        }
    }

    private fun setupSearch() {
        binding.etSearchKebutuhan.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                currentQuery = s.toString()
                applyFilters()
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupChips() {
        binding.chipGroupFilter.setOnCheckedStateChangeListener { _, checkedIds ->
            currentCategory = when (checkedIds.firstOrNull()) {
                R.id.chipSembako -> "Sembako"
                R.id.chipPakaian -> "Pakaian"
                R.id.chipUrgent -> "Urgent"
                else -> "Semua"
            }
            applyFilters()
        }
    }

    private fun applyFilters() {
        filteredList.clear()
        val query = currentQuery.lowercase(Locale.getDefault())
        val allKebutuhan = DataRepository.getAllKebutuhan()
        
        for (item in allKebutuhan) {
            val matchesQuery = item.judulKebutuhan.lowercase().contains(query) || 
                               item.namaPenerima.lowercase().contains(query)
            val matchesCategory = currentCategory == "Semua" || item.kategori == currentCategory
            
            if (matchesQuery && matchesCategory) {
                filteredList.add(item)
            }
        }
        kebutuhanAdapter.notifyDataSetChanged()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
