package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton

class ProfilFragment : Fragment() {

    private lateinit var sessionManager: SessionManager
    private lateinit var repository: RuanganRepository

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_profil, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sessionManager = SessionManager(requireContext())
        repository      = RuanganRepository(requireContext())

        // ── Data profil dari SharedPreferences ───────────
        val username = sessionManager.getUsername()
        val email    = sessionManager.getEmail()

        view.findViewById<TextView>(R.id.tvProfilNama).text  = username
        view.findViewById<TextView>(R.id.tvProfilEmail).text = email
        view.findViewById<TextView>(R.id.tvInfoNama).text    = username
        view.findViewById<TextView>(R.id.tvInfoEmail).text   = email

        // ── Stats dari SQLite ─────────────────────────────
        val total    = repository.getAllRuangan().size
        val dipinjam = repository.countByStatus("Dipinjam")
        val tersedia = repository.countByStatus("Tersedia")
        view.findViewById<TextView>(R.id.tvStatTotal).text   = total.toString()
        view.findViewById<TextView>(R.id.tvStatAktif).text   = dipinjam.toString()
        view.findViewById<TextView>(R.id.tvStatSelesai).text = tersedia.toString()

        // ── Logout dengan konfirmasi + clearSession ───────
        view.findViewById<MaterialButton>(R.id.btnLogout).setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Konfirmasi Keluar")
                .setMessage("Apakah Anda yakin ingin keluar dari akun $username?")
                .setPositiveButton("Keluar") { _, _ ->
                    sessionManager.clearSession()           // hapus SharedPreferences
                    val intent = Intent(requireContext(), LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }
}
