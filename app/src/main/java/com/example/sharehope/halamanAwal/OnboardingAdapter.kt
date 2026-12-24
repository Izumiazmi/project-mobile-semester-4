package com.example.sharehope.halamanAwal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.sharehope.R

data class OnboardingItem(
    val imageTop: Int,
    val imageMain: Int,
    val title: String,
    val description: String
)

class OnboardingAdapter(private val onboardingItems: List<OnboardingItem>) :
    RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {

    class OnboardingViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val ivOnboarding = view.findViewById<ImageView>(R.id.ivOnboarding)
        private val tvTitle = view.findViewById<TextView>(R.id.tvTitleOnboarding)
        private val tvDesc = view.findViewById<TextView>(R.id.tvDescOnboarding)

        fun bind(item: OnboardingItem) {
            ivOnboarding.setImageResource(item.imageMain)
            tvTitle.text = item.title
            tvDesc.text = item.description
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnboardingViewHolder {
        return OnboardingViewHolder(
            LayoutInflater.from(parent.context).inflate(
                R.layout.item_onboarding,
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: OnboardingViewHolder, position: Int) {
        holder.bind(onboardingItems[position])
    }

    override fun getItemCount(): Int = onboardingItems.size
}
