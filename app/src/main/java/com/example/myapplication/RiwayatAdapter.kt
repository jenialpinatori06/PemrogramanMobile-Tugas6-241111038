package com.example.myapplication

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RiwayatAdapter(private val list: List<Riwayat>) :
    RecyclerView.Adapter<RiwayatAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val viewStatusBar: View = view.findViewById(R.id.viewStatusBar)
        val tvNama: TextView = view.findViewById(R.id.tvRiwayatNamaRuangan)
        val tvTanggal: TextView = view.findViewById(R.id.tvRiwayatTanggal)
        val tvKeperluan: TextView = view.findViewById(R.id.tvRiwayatKeperluan)
        val tvStatus: TextView = view.findViewById(R.id.tvRiwayatStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_riwayat, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.tvNama.text = item.namaRuangan
        holder.tvTanggal.text = item.tanggal
        holder.tvKeperluan.text = item.keperluan
        holder.tvStatus.text = item.status

        when (item.status) {
            "Aktif" -> {
                holder.viewStatusBar.setBackgroundColor(Color.parseColor("#1565C0"))
                holder.tvStatus.setTextColor(Color.parseColor("#1565C0"))
                holder.tvStatus.setBackgroundColor(Color.parseColor("#E3F2FD"))
            }
            "Selesai" -> {
                holder.viewStatusBar.setBackgroundColor(Color.parseColor("#2E7D32"))
                holder.tvStatus.setTextColor(Color.parseColor("#2E7D32"))
                holder.tvStatus.setBackgroundColor(Color.parseColor("#E8F5E9"))
            }
            "Dibatalkan" -> {
                holder.viewStatusBar.setBackgroundColor(Color.parseColor("#C62828"))
                holder.tvStatus.setTextColor(Color.parseColor("#C62828"))
                holder.tvStatus.setBackgroundColor(Color.parseColor("#FFEBEE"))
            }
        }
    }
}
