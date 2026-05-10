package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RiwayatFragment : Fragment() {

    private lateinit var repository: RuanganRepository

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_riwayat, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        repository = RuanganRepository(requireContext())

        val rv = view.findViewById<RecyclerView>(R.id.rvRiwayat)
        rv.layoutManager = LinearLayoutManager(requireContext())

        // Konversi semua ruangan ke Riwayat (Dipinjam = Aktif, Tersedia = Selesai/sample)
        val dipinjam = repository.getAllRuangan()
            .filter { it.status == "Dipinjam" }
            .map { r ->
                Riwayat(
                    id           = r.id,
                    namaRuangan  = r.namaRuangan,
                    tanggal      = "${r.tanggal}  |  ${r.waktuMulai} – ${r.waktuSelesai}",
                    keperluan    = r.keperluan,
                    status       = "Aktif"
                )
            }

        // Tambahkan riwayat statis sebagai contoh riwayat selesai
        val riwayatSelesai = listOf(
            Riwayat(90, "Aula Utama",        "18 Apr 2026  |  13.00 – 16.00", "Acara BEM Universitas",       "Selesai"),
            Riwayat(91, "Lab Komputer 1",    "16 Apr 2026  |  10.00 – 12.00", "Praktikum Pemrograman Mobile","Selesai"),
            Riwayat(92, "Ruang Kelas A101",  "14 Apr 2026  |  08.00 – 10.00", "Presentasi Kelompok SI",      "Selesai"),
            Riwayat(93, "Ruang Diskusi C301","10 Apr 2026  |  14.00 – 16.00", "Diskusi Penelitian",          "Dibatalkan")
        )

        rv.adapter = RiwayatAdapter(dipinjam + riwayatSelesai)
    }
}
