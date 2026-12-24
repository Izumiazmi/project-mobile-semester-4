package com.example.sharehope.dashboard

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.sharehope.databinding.ItemKebutuhanPenerimaBinding
import com.example.sharehope.model.DataRepository
import com.example.sharehope.model.Kebutuhan

class KebutuhanPenerimaAdapter(private var listKebutuhan: MutableList<Kebutuhan>) :
    RecyclerView.Adapter<KebutuhanPenerimaAdapter.KebutuhanViewHolder>() {

    class KebutuhanViewHolder(val binding: ItemKebutuhanPenerimaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KebutuhanViewHolder {
        val binding = ItemKebutuhanPenerimaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return KebutuhanViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KebutuhanViewHolder, position: Int) {
        val kebutuhan = listKebutuhan[position]
        holder.binding.apply {
            tvJudulKebutuhanPenerima.text = kebutuhan.judulKebutuhan
            tvKategoriPenerima.text = "Kategori: ${kebutuhan.kategori}"
            tvStatusKebutuhan.text = kebutuhan.status

            Glide.with(root.context)
                .load(kebutuhan.fotoUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(ivKebutuhanPenerima)

            // Aksi Ubah
            btnEditKebutuhan.setOnClickListener {
                val intent = Intent(root.context, AddEditKebutuhanActivity::class.java).apply {
                    putExtra("EXTRA_EDIT_MODE", true)
                    putExtra("EXTRA_ID", kebutuhan.id)
                    putExtra("EXTRA_JUDUL", kebutuhan.judulKebutuhan)
                    putExtra("EXTRA_KATEGORI", kebutuhan.kategori)
                    putExtra("EXTRA_DESKRIPSI", kebutuhan.deskripsi)
                    putExtra("EXTRA_FOTO", kebutuhan.fotoUrl)
                }
                root.context.startActivity(intent)
            }

            // Aksi Hapus - TERHUBUNG KE REPOSITORY
            btnHapusKebutuhan.setOnClickListener {
                DataRepository.deleteKebutuhan(kebutuhan.id)
                listKebutuhan.removeAt(position)
                notifyItemRemoved(position)
                notifyItemRangeChanged(position, listKebutuhan.size)
                Toast.makeText(root.context, "Kebutuhan dihapus", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount(): Int = listKebutuhan.size

    fun updateData(newList: List<Kebutuhan>) {
        listKebutuhan.clear()
        listKebutuhan.addAll(newList)
        notifyDataSetChanged()
    }
}
