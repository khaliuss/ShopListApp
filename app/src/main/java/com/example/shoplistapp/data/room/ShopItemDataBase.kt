package com.example.shoplistapp.data.room

import android.app.Application
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [ShopItemModel::class], version = 1, exportSchema = false)
abstract class ShopItemDataBase : RoomDatabase() {

    abstract fun getShopItemDao(): ShopItemDao

    companion object {

        private var INSTANCE: ShopItemDataBase? = null
        private var DB_NAME = "db_name"
        private var LOCK = Any()

        fun getInstance(application: Application): ShopItemDataBase {
            INSTANCE?.let {
                return it
            }

            synchronized(LOCK) {
                INSTANCE?.let {
                    return it
                }

                val db = Room.databaseBuilder(
                    application,
                    ShopItemDataBase::class.java,
                    DB_NAME,
                ).build()

                INSTANCE = db
                return db
            }
        }

    }

}
