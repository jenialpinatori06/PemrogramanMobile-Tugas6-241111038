package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment() {

    private lateinit var repository: RuanganRepository
    private lateinit var sessionManager: SessionManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_home, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sessionManager = SessionManager(requireContext())
        repository      = RuanganRepository(requireContext())

        // ── Sambutan dari SharedPreferences ──────────────
        val username = sessionManager.getUsername()
        view.findViewById<TextView>(R.id.tvUsername).text = username

        // ── Stats dari SQLite ─────────────────────────────
        refreshStats(view)

        // ── RecyclerView: ruangan tersedia dari SQLite ────
        val rv = view.findViewById<RecyclerView>(R.id.rvRuanganHome)
        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.isNestedScrollingEnabled = false
        loadRuanganTersedia(rv)

        // ── Shortcut navigasi ─────────────────────────────
        view.findViewById<View>(R.id.cardCariRuangan).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, RuanganFragment())
                .addToBackStack(null).commit()
        }
        view.findViewById<View>(R.id.cardRiwayat).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, RiwayatFragment())
                .addToBackStack(null).commit()
        }
    }

    private fun refreshStats(view: View) {
        val total    = repository.getAllRuangan().size
        val tersedia = repository.countByStatus("Tersedia")
        val dipinjam = repository.countByStatus("Dipinjam")
        view.findViewById<TextView>(R.id.tvStatRuangan).text    = total.toString()
        view.findViewById<TextView>(R.id.tvStatTersedia).text   = tersedia.toString()
        view.findViewById<TextView>(R.id.tvStatPeminjaman).text = dipinjam.toString()
    }

    private fun loadRuanganTersedia(rv: RecyclerView) {
        val list = repository.getRuanganTersedia()
        rv.adapter = PeminjamanAdapter(list) { ruangan ->
            android.widget.Toast.makeText(
                requireContext(), "Pilih ${ruangan.namaRuangan} di tab Ruangan",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }
    }
}
