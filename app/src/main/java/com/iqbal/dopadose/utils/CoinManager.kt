package com.iqbal.dopadose.utils

import android.content.Context
import android.content.SharedPreferences

class CoinManager(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("DopaPrefs", Context.MODE_PRIVATE)

    fun getSaldo(): Int {
        return prefs.getInt("TOTAL_SALDO", 0)
    }

    fun tambahKoin(jumlah: Int) {
        val saldoBaru = getSaldo() + jumlah
        prefs.edit().putInt("TOTAL_SALDO", saldoBaru).apply()
    }

    fun kurangiKoin(jumlah: Int) {
        val saldoBaru = getSaldo() - jumlah
        prefs.edit().putInt("TOTAL_SALDO", saldoBaru).apply()
    }
}
