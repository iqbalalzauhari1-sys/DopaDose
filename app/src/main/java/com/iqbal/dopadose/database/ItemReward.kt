package com.iqbal.dopadose.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabel_item_reward")
data class ItemReward(
    @PrimaryKey(autoGenerate = true)
    val idItem: Int = 0,
    val namaBarang: String,
    val hargaKoin: Int,
    val sudahTercapai: Boolean = false
)