package com.iqbal.dopadose.database


import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [ItemReward::class, ItemMisi::class, RiwayatTransaksi::class], version = 1, exportSchema = false)
abstract class DopaDatabase : RoomDatabase() {

    abstract fun dopaWalletDao(): DopaDao

    companion object {
        @Volatile
        private var INSTANCE: DopaDatabase? = null

        fun getDatabase(context: Context): DopaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DopaDatabase::class.java,
                    "dopa_wallet_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}