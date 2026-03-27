package com.example.shoplistapp.domain.usecases

import androidx.lifecycle.LiveData
import com.example.shoplistapp.domain.entity.ShopItem
import com.example.shoplistapp.domain.repository.ShopItemRepository

class GetShopItemListUseCase(private val repository: ShopItemRepository) {

    operator fun invoke(): LiveData<List<ShopItem>>{
        return repository.getShopList()
    }

}