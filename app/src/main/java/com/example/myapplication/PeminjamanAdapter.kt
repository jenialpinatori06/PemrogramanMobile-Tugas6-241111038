package com.example.myapplication

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PeminjamanAdapter(
    private var list: List<PeminjamanModel>,
    private val onItemClick: (PeminjamanModel) -> Unit
) : RecyclerView.Adapter<PeminjamanAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvIcon      : TextView = v.findViewById(R.id.tvIconRuangan)
        val tvNama      : TextView = v.findViewById(R.id.tvNamaRuangan)
        val tvKapasitas : TextView = v.findViewById(R.id.tvKapasitas)
        val tvFasilitas : TextView = v.findViewById(R.id.tvFasilitas)
        val tvStatus    : TextView = v.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_ruangan, parent, false))

    override fun getItemCount() = list.size

    override fun onBindViewHolder(h: VH, pos: Int) {
        val r = list[pos]
        h.tvIcon.text      = r.icon
        h.tvNama.text      = r.namaRuangan
        h.tvKapasitas.text = "Kapasitas: ${r.kapasitas}"
        h.tvFasilitas.text = r.fasilitas
        h.tvStatus.text    = r.status
        h.tvStatus.setTextColor(Color.parseColor(r.getStatusColor()))
        h.tvStatus.setBackgroundColor(Color.parseColor(r.getStatusBgColor()))
        h.itemView.setOnClickListener { onItemClick(r) }
    }

    fun updateList(newList: List<PeminjamanModel>) {
        list = newList
        notifyDataSetChanged()
    }
}
