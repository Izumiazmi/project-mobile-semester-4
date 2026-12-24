package com.example.sharehope.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sharehope.R
import com.example.sharehope.databinding.FragmentHomeDonaturBinding
import com.example.sharehope.model.DataRepository
import com.example.sharehope.model.Kebutuhan
import com.example.sharehope.model.UserRepository
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeDonaturFragment : Fragment() {

    private var _binding: FragmentHomeDonaturBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeDonaturBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val user = UserRepository.getCurrentUser()
        binding.tvWelcomeName.text = "Halo, ${user?.name ?: "Donatur"}! 👋"

        setupUrgentRecyclerView()

        // Handle Search Bar di Home
        binding.etSearchHome.setOnEditorActionListener { _: TextView, actionId: Int, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH || actionId == EditorInfo.IME_ACTION_DONE) {
                val query = binding.etSearchHome.text.toString()
                navigateToSearch(query)
                true
            } else {
                false
            }
        }

        binding.cardSembako.setOnClickListener { navigateToSearch("Sembako") }
        binding.cardPakaian.setOnClickListener { navigateToSearch("Pakaian") }
        binding.cardUrgent.setOnClickListener { navigateToSearch("Urgent") }

        binding.cardFeatured.setOnClickListener {
            val intent = Intent(activity, DetailKebutuhanActivity::class.java).apply {
                putExtra("EXTRA_JUDUL", "Bantuan Rumah Yatim Sejahtera")
                putExtra("EXTRA_PENERIMA", "Rumah Yatim Sejahtera")
                putExtra("EXTRA_KATEGORI", "Urgent")
                putExtra("EXTRA_DESKRIPSI", "Kami membutuhkan bantuan mendesak berupa pakaian sekolah dan alat tulis untuk 30 anak panti asuhan kami.")
                putExtra("EXTRA_FOTO", "")
            }
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        val user = UserRepository.getCurrentUser()
        binding.tvWelcomeName.text = "Halo, ${user?.name ?: "Donatur"}! 👋"
        setupUrgentRecyclerView()
    }

    private fun setupUrgentRecyclerView() {
        val listUrgent = DataRepository.getAllKebutuhan().filter { it.kategori == "Urgent" }
        val adapter = KebutuhanAdapter(listUrgent)
        binding.rvUrgentHome.apply {
            layoutManager = LinearLayoutManager(context)
            this.adapter = adapter
            isNestedScrollingEnabled = false
        }
    }

    private fun navigateToSearch(query: String = "") {
        // Kita bisa menggunakan FragmentManager untuk berkirim data antar fragment
        val searchFragment = SearchDonaturFragment().apply {
            arguments = Bundle().apply {
                putString("SEARCH_QUERY", query)
            }
        }
        
        val bottomNav = activity?.findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav?.selectedItemId = R.id.nav_search
        
        // Ganti fragment yang ada di container
        activity?.supportFragmentManager?.beginTransaction()
            ?.replace(R.id.fragment_container, searchFragment)
            ?.commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
