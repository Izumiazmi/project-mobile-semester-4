package com.example.sharehope.dashboard

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.sharehope.R
import com.example.sharehope.databinding.ItemKebutuhanBinding
import com.example.sharehope.model.Kebutuhan

class KebutuhanAdapter(private val listKebutuhan: List<Kebutuhan>) :
    RecyclerView.Adapter<KebutuhanAdapter.KebutuhanViewHolder>() {

    class KebutuhanViewHolder(val binding: ItemKebutuhanBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KebutuhanViewHolder {
        val binding = ItemKebutuhanBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return KebutuhanViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KebutuhanViewHolder, position: Int) {
        val kebutuhan = listKebutuhan[position]
        holder.binding.apply {
            tvJudulKebutuhan.text = kebutuhan.judulKebutuhan
            tvNamaPenerima.text = kebutuhan.namaPenerima
            tvKategori.text = kebutuhan.kategori
            
            Glide.with(root.context)
                .load(kebutuhan.fotoUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(ivFotoKebutuhan)

            // Aksi saat item diklik
            root.setOnClickListener {
                val intent = Intent(root.context, DetailKebutuhanActivity::class.java).apply {
                    putExtra("EXTRA_JUDUL", kebutuhan.judulKebutuhan)
                    putExtra("EXTRA_PENERIMA", kebutuhan.namaPenerima)
                    putExtra("EXTRA_KATEGORI", kebutuhan.kategori)
                    putExtra("EXTRA_DESKRIPSI", kebutuhan.deskripsi)
                    putExtra("EXTRA_FOTO", kebutuhan.fotoUrl)
                }
                root.context.startActivity(intent)
            }
        }
    }

    override fun getItemCount(): Int = listKebutuhan.size
}
