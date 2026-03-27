package com.example.shoplistapp.data

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.example.shoplistapp.data.room.ShopItemDataBase
import com.example.shoplistapp.data.room.ShopListMapper
import com.example.shoplistapp.domain.entity.ShopItem
import com.example.shoplistapp.domain.repository.ShopItemRepository

class ShopItemRepositoryImpl(application: Application) : ShopItemRepository {

    private val dao = ShopItemDataBase.getInstance(application).getShopItemDao()
    private val mapper = ShopListMapper()

    override fun getShopItem(shopItemId: Int): ShopItem {
        val shopItemModel = dao.getShopItem(shopItemId)
        return mapper.shopItemModelToShopItem(shopItemModel)
    }

    override fun getShopList(): LiveData<List<ShopItem>> =
        dao.getShopItemList().map {
            mapper.shopItemListModelToShopItemList(it)
        }


    override suspend fun editShopItem(shopItem: ShopItem) {
        val shopItemModel = mapper.shopItemToShopItemModel(shopItem)
        dao.addShopItem(shopItemModel)
    }

    override suspend fun deleteItem(shopItem: ShopItem) {
        dao.deleteShopItem(shopItem.id)
    }

    override suspend fun addShopItem(shopItem: ShopItem) {
        val shopItemModel = mapper.shopItemToShopItemModel(shopItem)
        dao.addShopItem(shopItemModel)
    }

}