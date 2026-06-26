package com.iqbal.dopadose.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabel_riwayat")
data class RiwayatTransaksi(
    @PrimaryKey(autoGenerate = true)
    val idRiwayat: Int = 0,
    val judulTransaksi: String,
    val tipe: String,
    val jumlahKoin: Int,
    val waktuTransaksi: Long = System.currentTimeMillis()
)