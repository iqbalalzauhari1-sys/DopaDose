package com.iqbal.dopadose.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabel_misi")
data class ItemMisi(
    @PrimaryKey(autoGenerate = true)
    val idMisi: Int = 0,
    val namaMisi: String,
    val koinReward: Int
)