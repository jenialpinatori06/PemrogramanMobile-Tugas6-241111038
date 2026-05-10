package com.example.myapplication

data class Riwayat(
    val id: Int,
    val namaRuangan: String,
    val tanggal: String,
    val keperluan: String,
    val status: String   // "Aktif" / "Selesai" / "Dibatalkan"
)
