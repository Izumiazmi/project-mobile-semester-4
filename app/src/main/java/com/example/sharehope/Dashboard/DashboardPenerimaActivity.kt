package com.example.sharehope.dashboard

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.sharehope.R
import com.example.sharehope.databinding.ActivityDashboardPenerimaBinding

class DashboardPenerimaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardPenerimaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardPenerimaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set fragment awal (Beranda Penerima)
        replaceFragment(HomePenerimaFragment())

        binding.bottomNavPenerima.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home_penerima -> replaceFragment(HomePenerimaFragment())
                R.id.nav_kebutuhan -> replaceFragment(KebutuhanPenerimaFragment())
                R.id.nav_donasi_masuk -> replaceFragment(DonasiMasukFragment())
                R.id.nav_profile_penerima -> replaceFragment(ProfilePenerimaFragment())
                else -> false
            }
            true
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.fragment_container_penerima, fragment)
        fragmentTransaction.commit()
    }
}
