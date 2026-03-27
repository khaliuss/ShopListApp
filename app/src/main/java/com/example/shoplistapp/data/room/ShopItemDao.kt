package com.example.shoplistapp.data.room

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.shoplistapp.domain.entity.ShopItem

@Dao
interface ShopItemDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE )
    fun addShopItem(shopItem: ShopItemModel)

    @Query("SELECT * FROM shop_item WHERE id=:shopItemId")
    fun getShopItem(shopItemId: Int): ShopItemModel

    @Query("SELECT * FROM shop_item")
    fun getShopItemList(): LiveData<List<ShopItemModel>>

    @Query("DELETE FROM shop_item WHERE id=:shopItemId")
    fun deleteShopItem(shopItemId: Int)

}