package com.example.shoplistapp.domain.usecases

import com.example.shoplistapp.domain.entity.ShopItem
import com.example.shoplistapp.domain.repository.ShopItemRepository

class GetShopItemUseCase(private val repository: ShopItemRepository) {

    operator fun invoke(shopId:Int): ShopItem{
        return repository.getShopItem(shopId)
    }

}