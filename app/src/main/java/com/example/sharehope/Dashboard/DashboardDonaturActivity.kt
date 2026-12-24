package com.example.sharehope.dashboard

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.sharehope.R
import com.example.sharehope.databinding.ActivityDashboardDonaturBinding

class DashboardDonaturActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardDonaturBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardDonaturBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set fragment awal (Beranda) tanpa animasi
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, HomeDonaturFragment())
            .commit()

        val badge = binding.bottomNav.getOrCreateBadge(R.id.nav_donasi)
        badge.isVisible = false // Default sembunyi

        binding.bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> replaceFragment(HomeDonaturFragment())
                R.id.nav_search -> replaceFragment(SearchDonaturFragment())
                R.id.nav_donasi -> {
                    replaceFragment(DonasiDonaturFragment())
                    badge.isVisible = false
                }
                R.id.nav_profile -> replaceFragment(ProfileDonaturFragment())
                else -> false
            }
            true
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        // Tambahkan animasi transisi halus (Fade In/Out)
        fragmentTransaction.setCustomAnimations(
            android.R.anim.fade_in,
            android.R.anim.fade_out
        )
        fragmentTransaction.replace(R.id.fragment_container, fragment)
        fragmentTransaction.commit()
    }
}
