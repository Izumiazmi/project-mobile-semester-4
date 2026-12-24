package com.example.sharehope.dashboard

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.sharehope.R
import com.example.sharehope.databinding.ItemDonasiBinding
import com.example.sharehope.model.Donasi

class DonasiAdapter(private val listDonasi: List<Donasi>) :
    RecyclerView.Adapter<DonasiAdapter.DonasiViewHolder>() {

    class DonasiViewHolder(val binding: ItemDonasiBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DonasiViewHolder {
        val binding = ItemDonasiBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return DonasiViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DonasiViewHolder, position: Int) {
        val donasi = listDonasi[position]
        holder.binding.apply {
            tvNamaBarangDonasi.text = donasi.namaBarang
            tvTargetDonasi.text = "Untuk: ${donasi.judulKebutuhan}"
            tvTanggalDonasi.text = donasi.tanggal
            tvStatusDonasi.text = donasi.status

            // Logika warna status
            when (donasi.status) {
                "Selesai" -> {
                    tvStatusDonasi.setTextColor(root.context.getColor(android.R.color.holo_green_dark))
                }
                "Ditolak" -> {
                    tvStatusDonasi.setTextColor(root.context.getColor(android.R.color.holo_red_dark))
                }
                else -> {
                    tvStatusDonasi.setTextColor(root.context.getColor(R.color.orange_primary))
                }
            }

            Glide.with(root.context)
                .load(donasi.fotoBarangUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(ivFotoDonasi)

            // Menghubungkan ke Detail Donasi
            root.setOnClickListener {
                val intent = Intent(root.context, DetailDonasiActivity::class.java).apply {
                    putExtra("EXTRA_NAMA_BARANG", donasi.namaBarang)
                    putExtra("EXTRA_TARGET", donasi.judulKebutuhan)
                    putExtra("EXTRA_STATUS", donasi.status)
                    putExtra("EXTRA_TANGGAL", donasi.tanggal)
                    putExtra("EXTRA_JUMLAH", donasi.jumlah)
                    putExtra("EXTRA_FOTO", donasi.fotoBarangUrl)
                }
                root.context.startActivity(intent)
            }
        }
    }

    override fun getItemCount(): Int = listDonasi.size
}
