package com.example.shoplistapp.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.shoplistapp.data.ShopItemRepositoryImpl
import com.example.shoplistapp.domain.entity.ShopItem
import com.example.shoplistapp.domain.usecases.DeleteShopItemUseCase
import com.example.shoplistapp.domain.usecases.EditShopItemUseCase
import com.example.shoplistapp.domain.usecases.GetShopItemListUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application){

    private val repository = ShopItemRepositoryImpl(application)

    private val getShopItemListUseCase = GetShopItemListUseCase(repository)

    private val editShopItemUseCase = EditShopItemUseCase(repository)
    private val deleteShopItemUseCase = DeleteShopItemUseCase(repository)

    fun getShopItemList() = getShopItemListUseCase()

    private val scope = CoroutineScope(Dispatchers.IO)

    fun changeEnable(shopItem: ShopItem){
        scope.launch {
            val changed = shopItem.copy(isActive = !shopItem.isActive)
            editShopItemUseCase(changed)
        }
    }

    fun deleteShopItem(shopItem: ShopItem){
        scope.launch {
            deleteShopItemUseCase(shopItem)
        }
    }

}