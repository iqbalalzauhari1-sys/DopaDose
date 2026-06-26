package com.iqbal.dopadose.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.iqbal.dopadose.database.DopaDatabase
import com.iqbal.dopadose.database.ItemMisi
import com.iqbal.dopadose.database.ItemReward
import com.iqbal.dopadose.database.RiwayatTransaksi
import com.iqbal.dopadose.repository.DopaRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DopaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: DopaRepository
    val semuaItem: LiveData<List<ItemReward>>
    val semuaMisi: LiveData<List<ItemMisi>>
    val semuaRiwayat: LiveData<List<RiwayatTransaksi>>

    init {
        val dopaDao = DopaDatabase.getDatabase(application).dopaWalletDao()
        repository = DopaRepository(dopaDao)

        semuaItem = repository.semuaItem.asLiveData()
        semuaMisi = repository.semuaMisi.asLiveData()
        semuaRiwayat = repository.semuaRiwayat.asLiveData()
    }

    fun insertItem(item: ItemReward) {
        viewModelScope.launch(Dispatchers.IO) { repository.insertItem(item) }
    }

    fun deleteItem(item: ItemReward) {
        viewModelScope.launch(Dispatchers.IO) { repository.deleteItem(item) }
    }

    fun updateItem(item: ItemReward) {
        viewModelScope.launch(Dispatchers.IO) { repository.updateItem(item) }
    }

    fun searchItem(query: String): LiveData<List<ItemReward>> {
        return repository.searchItem(query).asLiveData()
    }

    fun insertMisi(misi: ItemMisi) {
        viewModelScope.launch(Dispatchers.IO) { repository.insertMisi(misi) }
    }

    fun deleteMisi(misi: ItemMisi) {
        viewModelScope.launch(Dispatchers.IO) { repository.deleteMisi(misi) }
    }

    fun updateMisi(misi: ItemMisi) {
        viewModelScope.launch(Dispatchers.IO) { repository.updateMisi(misi) }
    }

    fun insertRiwayat(riwayat: RiwayatTransaksi) {
        viewModelScope.launch(Dispatchers.IO) { repository.insertRiwayat(riwayat) }
    }
}