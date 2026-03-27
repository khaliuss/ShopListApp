package com.example.shoplistapp.data.room

import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.example.shoplistapp.domain.entity.ShopItem

class ShopListMapper {


    fun shopItemModelToShopItem(shopItemModel: ShopItemModel): ShopItem {
        return ShopItem(
            id = shopItemModel.id,
            productName = shopItemModel.productName,
            productCount = shopItemModel.productCount,
            isActive = shopItemModel.isActive
        )
    }

    fun shopItemToShopItemModel(shopItem: ShopItem): ShopItemModel {
        return ShopItemModel(
            id = shopItem.id,
            productName = shopItem.productName,
            productCount = shopItem.productCount,
            isActive = shopItem.isActive
        )
    }

    fun shopItemListModelToShopItemList(modelList: List<ShopItemModel>): List<ShopItem> {
        return modelList.map { shopItemModelToShopItem(it) }
    }
}