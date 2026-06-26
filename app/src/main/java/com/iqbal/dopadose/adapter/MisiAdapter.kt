package com.iqbal.dopadose.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.iqbal.dopadose.R
import com.iqbal.dopadose.database.ItemMisi

class MisiAdapter(
    private val onKlaimClick: (ItemMisi) -> Unit,
    private val onEditClick: (ItemMisi) -> Unit
) : RecyclerView.Adapter<MisiAdapter.MisiViewHolder>() {

    private var daftarMisi = emptyList<ItemMisi>()

    class MisiViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tv_nama_misi)
        val tvKoin: TextView = itemView.findViewById(R.id.tv_koin_misi)
        val btnEdit: ImageView = itemView.findViewById(R.id.btn_edit_misi)
        val btnKlaim: Button = itemView.findViewById(R.id.btn_klaim)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MisiViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_misi, parent, false)
        return MisiViewHolder(view)
    }

    override fun onBindViewHolder(holder: MisiViewHolder, position: Int) {
        val misi = daftarMisi[position]
        holder.tvNama.text = misi.namaMisi
        holder.tvKoin.text = "+${misi.koinReward} \uD83E\uDE99"

        holder.btnKlaim.setOnClickListener { onKlaimClick(misi) }

        holder.btnEdit.setOnClickListener { onEditClick(misi) }
    }

    override fun getItemCount(): Int = daftarMisi.size

    fun setData(misiList: List<ItemMisi>) {
        this.daftarMisi = misiList
        notifyDataSetChanged()
    }
}