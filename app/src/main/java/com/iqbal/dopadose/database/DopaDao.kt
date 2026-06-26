package com.iqbal.dopadose.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface DopaDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItemReward(item: ItemReward)

    @Update
    suspend fun updateItemReward(item: ItemReward)

    @Delete
    suspend fun deleteItemReward(item: ItemReward)

    @Query("SELECT * FROM tabel_item_reward ORDER BY idItem DESC")
    fun getAllItemReward(): Flow<List<ItemReward>>

    @Query("SELECT * FROM tabel_item_reward WHERE namaBarang LIKE '%' || :searchQuery || '%'")
    fun searchItemReward(searchQuery: String): Flow<List<ItemReward>>

    @Insert
    suspend fun insertMisi(misi: ItemMisi)

    @Update
    suspend fun updateMisi(misi: ItemMisi)

    @Delete
    suspend fun deleteMisi(misi: ItemMisi)

    @Query("SELECT * FROM tabel_misi ORDER BY idMisi DESC")
    fun getAllMisi(): Flow<List<ItemMisi>>

    @Insert
    suspend fun insertRiwayat(riwayat: RiwayatTransaksi)

    @Query("SELECT * FROM tabel_riwayat ORDER BY idRiwayat DESC")
    fun getAllRiwayat(): Flow<List<RiwayatTransaksi>>
}