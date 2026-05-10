package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class RuanganFragment : Fragment() {

    private lateinit var repository: RuanganRepository
    private lateinit var adapter: PeminjamanAdapter
    private lateinit var rv: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_ruangan, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        repository = RuanganRepository(requireContext())

        rv = view.findViewById(R.id.rvRuangan)
        rv.layoutManager = LinearLayoutManager(requireContext())
        loadRuangan()

        // FAB → dialog tambah ruangan baru (CREATE)
        view.findViewById<FloatingActionButton>(R.id.fabTambahRuangan)
            .setOnClickListener { showTambahRuanganDialog() }
    }

    // ── READ ──────────────────────────────────────────────
    private fun loadRuangan() {
        adapter = PeminjamanAdapter(repository.getAllRuangan()) { ruangan ->
            showDetailDialog(ruangan)
        }
        rv.adapter = adapter
    }

    // ── Detail Dialog (UPDATE + DELETE) ───────────────────
    private fun showDetailDialog(r: PeminjamanModel) {
        val info = buildString {
            append("Kapasitas : ${r.kapasitas}\n")
            append("Fasilitas : ${r.fasilitas}\n")
            append("Status    : ${r.status}\n")
            if (r.status == "Dipinjam") {
                append("\n📅 ${r.tanggal}  |  ${r.waktuMulai} – ${r.waktuSelesai}")
                append("\n📝 ${r.keperluan}")
            }
        }

        val builder = AlertDialog.Builder(requireContext())
            .setTitle("${r.icon}  ${r.namaRuangan}")
            .setMessage(info)

        if (r.status == "Tersedia") {
            builder.setPositiveButton("Pinjam Ruangan") { _, _ ->
                showPinjamDialog(r)
            }
        } else {
            builder.setPositiveButton("Kembalikan") { _, _ ->
                repository.kembalikanRuangan(r.id)
                loadRuangan()
                Toast.makeText(requireContext(), "✅ Ruangan dikembalikan", Toast.LENGTH_SHORT).show()
            }
        }

        builder
            .setNegativeButton("Hapus") { _, _ ->
                AlertDialog.Builder(requireContext())
                    .setTitle("Konfirmasi Hapus")
                    .setMessage("Hapus ${r.namaRuangan} dari daftar?")
                    .setPositiveButton("Hapus") { _, _ ->
                        repository.deleteRuangan(r.id)
                        loadRuangan()
                        Toast.makeText(requireContext(), "Ruangan dihapus", Toast.LENGTH_SHORT).show()
                    }
                    .setNegativeButton("Batal", null)
                    .show()
            }
            .setNeutralButton("Tutup", null)
            .show()
    }

    // ── Pinjam Dialog (UPDATE status → Dipinjam) ──────────
    private fun showPinjamDialog(r: PeminjamanModel) {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialog_pinjam_ruangan, null)

        AlertDialog.Builder(requireContext())
            .setTitle("📋 Pinjam ${r.namaRuangan}")
            .setView(dialogView)
            .setPositiveButton("Ajukan Pinjam") { _, _ ->
                val tanggal  = dialogView.findViewById<EditText>(R.id.etTanggal).text.toString().trim()
                val mulai    = dialogView.findViewById<EditText>(R.id.etWaktuMulai).text.toString().trim()
                val selesai  = dialogView.findViewById<EditText>(R.id.etWaktuSelesai).text.toString().trim()
                val keperluan= dialogView.findViewById<EditText>(R.id.etKeperluan).text.toString().trim()

                if (tanggal.isEmpty() || mulai.isEmpty() || selesai.isEmpty() || keperluan.isEmpty()) {
                    Toast.makeText(requireContext(), "Semua field wajib diisi!", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                repository.pinjamRuangan(r.id, tanggal, mulai, selesai, keperluan)
                loadRuangan()
                Toast.makeText(requireContext(),
                    "✅ ${r.namaRuangan} berhasil dipinjam!", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    // ── Tambah Ruangan Dialog (CREATE) ────────────────────
    private fun showTambahRuanganDialog() {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialog_tambah_ruangan, null)

        AlertDialog.Builder(requireContext())
            .setTitle("➕ Tambah Ruangan Baru")
            .setView(dialogView)
            .setPositiveButton("Simpan") { _, _ ->
                val nama      = dialogView.findViewById<EditText>(R.id.etNamaRuangan).text.toString().trim()
                val kapasitas = dialogView.findViewById<EditText>(R.id.etKapasitas).text.toString().trim()
                val fasilitas = dialogView.findViewById<EditText>(R.id.etFasilitas).text.toString().trim()

                if (nama.isEmpty() || kapasitas.isEmpty() || fasilitas.isEmpty()) {
                    Toast.makeText(requireContext(), "Semua field wajib diisi!", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                val baru = PeminjamanModel(0, nama, kapasitas, fasilitas, "🏫",
                    "Tersedia", "", "", "", "")
                repository.addRuangan(baru)
                loadRuangan()
                Toast.makeText(requireContext(), "✅ Ruangan berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}
