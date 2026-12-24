package com.example.sharehope.model

data class Kebutuhan(
    val id: String = "",
    val namaPenerima: String = "",
    val judulKebutuhan: String = "",
    val deskripsi: String = "",
    val kategori: String = "",
    val fotoUrl: String = "",
    val status: String = "Aktif"
)
