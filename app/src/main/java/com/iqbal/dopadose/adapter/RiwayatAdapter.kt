package com.iqbal.dopadose.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.iqbal.dopadose.R
import com.iqbal.dopadose.database.RiwayatTransaksi
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class RiwayatAdapter : RecyclerView.Adapter<RiwayatAdapter.RiwayatViewHolder>() {

    private var daftarRiwayat = emptyList<RiwayatTransaksi>()

    class RiwayatViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvJudul: TextView = itemView.findViewById(R.id.tv_judul_transaksi)
        val tvTanggal: TextView = itemView.findViewById(R.id.tv_tanggal_transaksi)
        val tvJumlah: TextView = itemView.findViewById(R.id.tv_jumlah_koin)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RiwayatViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_riwayat, parent, false)
        return RiwayatViewHolder(view)
    }

    override fun onBindViewHolder(holder: RiwayatViewHolder, position: Int) {
        val riwayat = daftarRiwayat[position]
        holder.tvJudul.text = riwayat.judulTransaksi

        val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
        holder.tvTanggal.text = sdf.format(Date(riwayat.waktuTransaksi))

        if (riwayat.tipe == "+") {
            holder.tvJumlah.text = "+${riwayat.jumlahKoin} \uD83E\uDE99"
            holder.tvJumlah.setTextColor(Color.parseColor("#4CAF50"))
        } else {
            holder.tvJumlah.text = "-${riwayat.jumlahKoin} \uD83E\uDE99"
            holder.tvJumlah.setTextColor(Color.parseColor("#F44336"))
        }
    }

    override fun getItemCount(): Int = daftarRiwayat.size

    fun setData(riwayatList: List<RiwayatTransaksi>) {
        this.daftarRiwayat = riwayatList
        notifyDataSetChanged()
    }
}