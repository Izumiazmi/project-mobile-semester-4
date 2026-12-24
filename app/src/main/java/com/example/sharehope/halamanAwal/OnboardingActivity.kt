package com.example.sharehope.halamanAwal

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.sharehope.R

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var btnLanjutkan: Button
    private lateinit var tvLewati: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        viewPager = findViewById(R.id.viewPagerOnboarding)
        btnLanjutkan = findViewById(R.id.btnLanjutkan)
        tvLewati = findViewById(R.id.tvLewati)

        // Data onboarding (Menggunakan class dari OnboardingAdapter.kt)
        val onboardingItems = listOf(
            OnboardingItem(
                android.R.drawable.ic_menu_gallery,
                android.R.drawable.ic_menu_gallery,
                "Selamat Datang di\nShareHope",
                "Platform berbagi sembako dan pakaian layak untuk membantu saudara kita yang membutuhkan"
            ),
            OnboardingItem(
                android.R.drawable.ic_menu_gallery,
                android.R.drawable.ic_menu_gallery,
                "Berbagi Itu Mudah",
                "Pilih kampanye, tentukan donasi, dan kami akan menyalurkannya langsung ke panti"
            ),
            OnboardingItem(
                android.R.drawable.ic_menu_gallery,
                android.R.drawable.ic_menu_gallery,
                "Transparan & Terpercaya",
                "Lacak donasi Anda secara real-time dan lihat dampak nyata dari kebaikan Anda"
            )
        )

        val adapter = OnboardingAdapter(onboardingItems)
        viewPager.adapter = adapter

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                if (position == onboardingItems.size - 1) {
                    btnLanjutkan.text = "Mulai Sekarang"
                } else {
                    btnLanjutkan.text = "Lanjutkan"
                }
            }
        })

        btnLanjutkan.setOnClickListener {
            if (viewPager.currentItem < onboardingItems.size - 1) {
                viewPager.currentItem = viewPager.currentItem + 1
            } else {
                pindahKeHalamanRole()
            }
        }

        tvLewati.setOnClickListener {
            pindahKeHalamanRole()
        }
    }

    private fun pindahKeHalamanRole() {
        val intent = Intent(this, RoleSelectionActivity::class.java)
        startActivity(intent)
        finish()
    }
}
