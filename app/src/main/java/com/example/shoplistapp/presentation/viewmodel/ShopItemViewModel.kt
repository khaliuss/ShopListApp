package com.example.shoplistapp.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.shoplistapp.data.ShopItemRepositoryImpl
import com.example.shoplistapp.domain.entity.ShopItem
import com.example.shoplistapp.domain.usecases.AddShopItemUseCase
import com.example.shoplistapp.domain.usecases.DeleteShopItemUseCase
import com.example.shoplistapp.domain.usecases.EditShopItemUseCase
import com.example.shoplistapp.domain.usecases.GetShopItemUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ShopItemViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ShopItemRepositoryImpl(application)

    private val addShopItemUseCase = AddShopItemUseCase(repository)
    private val getShopItemUseCase = GetShopItemUseCase(repository)

    private val editShopItemUseCase = EditShopItemUseCase(repository)

    private val _nameErrorLd = MutableLiveData<Boolean>()
    val nameErrorLd: LiveData<Boolean>
        get() = _nameErrorLd

    private val _countErrorLd = MutableLiveData<Boolean>()
    val countErrorLd: LiveData<Boolean>
        get() = _countErrorLd

    private val scope = CoroutineScope(Dispatchers.Default)

    fun addShopItem(name: String, count: String) {
        val validField = isValidValue(name, count)

        if (validField) {
            scope.launch {
                val shopItem = ShopItem(productName = name, productCount = count.toInt())
                addShopItemUseCase(shopItem)
            }
        }

    }

    fun resetNameError(){
        _nameErrorLd.value = false
    }

    fun resetCountError(){
        _countErrorLd.value = false
    }
    private fun isValidValue(name: String, count: String): Boolean {
        var result = true
        if (name.isBlank()) {
            _nameErrorLd.value = true
            result = false
        }

        if (count.isBlank()) {
            _countErrorLd.value = true
            result = false
        }
        return result
    }

    fun getShopItem(shopItemId: Int): ShopItem {
        return getShopItemUseCase(shopItemId)
    }

}