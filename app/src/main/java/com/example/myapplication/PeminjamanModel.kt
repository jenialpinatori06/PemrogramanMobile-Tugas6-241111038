package com.example.myapplication

data class PeminjamanModel(
    val id: Int,
    val namaRuangan: String,
    val kapasitas: String,
    val fasilitas: String,
    val icon: String,
    val tanggal: String,
    val waktuMulai: String,
    val waktuSelesai: String,
    val keperluan: String,
    val status: String   // "Tersedia" / "Dipinjam"
) {
    fun getStatusColor(): String = when (status) {
        "Tersedia"  -> "#2E7D32"
        "Dipinjam"  -> "#C62828"
        else        -> "#757575"
    }
    fun getStatusBgColor(): String = when (status) {
        "Tersedia"  -> "#E8F5E9"
        "Dipinjam"  -> "#FFEBEE"
        else        -> "#F5F5F5"
    }
}
