package com.example.shoplistapp.domain.repository

import androidx.lifecycle.LiveData
import com.example.shoplistapp.domain.entity.ShopItem

interface ShopItemRepository {

    fun getShopItem(shopItemId:Int): ShopItem

    fun getShopList(): LiveData<List<ShopItem>>

    suspend fun editShopItem(shopItem: ShopItem)

    suspend fun deleteItem(shopItem: ShopItem)

    suspend fun addShopItem(shopItem: ShopItem)

}