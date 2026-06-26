package com.iqbal.dopadose.repository

import com.iqbal.dopadose.database.DopaDao
import com.iqbal.dopadose.database.ItemMisi
import com.iqbal.dopadose.database.ItemReward
import com.iqbal.dopadose.database.RiwayatTransaksi
import kotlinx.coroutines.flow.Flow

class DopaRepository(private val dopaDao: DopaDao) {

    val semuaItem: Flow<List<ItemReward>> = dopaDao.getAllItemReward()
    val semuaMisi: Flow<List<ItemMisi>> = dopaDao.getAllMisi()
    val semuaRiwayat: Flow<List<RiwayatTransaksi>> = dopaDao.getAllRiwayat()

    suspend fun insertItem(item: ItemReward) {
        dopaDao.insertItemReward(item)
    }

    suspend fun deleteItem(item: ItemReward) {
        dopaDao.deleteItemReward(item)
    }

    suspend fun updateItem(item: ItemReward) {
        dopaDao.updateItemReward(item)
    }

    fun searchItem(query: String): Flow<List<ItemReward>> {
        return dopaDao.searchItemReward(query)
    }

    suspend fun insertMisi(misi: ItemMisi) {
        dopaDao.insertMisi(misi)
    }

    suspend fun deleteMisi(misi: ItemMisi) {
        dopaDao.deleteMisi(misi)
    }

    suspend fun updateMisi(misi: ItemMisi) {
        dopaDao.updateMisi(misi)
    }

    suspend fun insertRiwayat(riwayat: RiwayatTransaksi) {
        dopaDao.insertRiwayat(riwayat)
    }
}