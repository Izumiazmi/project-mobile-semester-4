package com.example.sharehope.model

data class Donasi(
    val id: String = "",
    val judulKebutuhan: String = "",
    val namaBarang: String = "",
    val jumlah: String = "",
    val fotoBarangUrl: String = "",
    val status: String = "Diajukan", // Diajukan, Diterima, Ditolak, Dikirim, Selesai
    val tanggal: String = ""
)
