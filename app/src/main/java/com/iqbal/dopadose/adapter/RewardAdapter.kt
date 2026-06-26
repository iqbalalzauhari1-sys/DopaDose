package com.iqbal.dopadose.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.iqbal.dopadose.R
import com.iqbal.dopadose.database.ItemReward

class RewardAdapter(
    private val onTukarClick: (ItemReward) -> Unit,
    private val onEditClick: (ItemReward) -> Unit
) : RecyclerView.Adapter<RewardAdapter.RewardViewHolder>() {

    private var daftarReward = emptyList<ItemReward>()

    class RewardViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNamaBarang: TextView = itemView.findViewById(R.id.tv_nama_barang)
        val tvHargaKoin: TextView = itemView.findViewById(R.id.tv_harga_koin)
        val btnTukar: Button = itemView.findViewById(R.id.btn_tukar)
        val btnEdit: ImageView = itemView.findViewById(R.id.btn_edit_reward)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RewardViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_reward, parent, false)
        return RewardViewHolder(view)
    }

    override fun onBindViewHolder(holder: RewardViewHolder, position: Int) {
        val currentItem = daftarReward[position]
        holder.tvNamaBarang.text = currentItem.namaBarang
        holder.tvHargaKoin.text = "\uD83E\uDE99 ${currentItem.hargaKoin} Koin"

        holder.btnTukar.setOnClickListener { onTukarClick(currentItem) }
        holder.btnEdit.setOnClickListener { onEditClick(currentItem) }
    }

    override fun getItemCount(): Int = daftarReward.size

    fun setData(rewardList: List<ItemReward>) {
        this.daftarReward = rewardList
        notifyDataSetChanged()
    }
}