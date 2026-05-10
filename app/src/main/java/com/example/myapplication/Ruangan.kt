package com.example.myapplication

data class Ruangan(
    val id: Int,
    val nama: String,
    val kapasitas: String,
    val fasilitas: String,
    val status: String,   // "Tersedia" / "Dipinjam"
    val icon: String
)
