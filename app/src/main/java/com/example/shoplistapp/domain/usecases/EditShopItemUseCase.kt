package com.example.shoplistapp.domain.usecases

import com.example.shoplistapp.domain.entity.ShopItem
import com.example.shoplistapp.domain.repository.ShopItemRepository

class EditShopItemUseCase(private val repository: ShopItemRepository) {

    suspend operator fun invoke(shopItem: ShopItem){
        repository.editShopItem(shopItem)
    }

}