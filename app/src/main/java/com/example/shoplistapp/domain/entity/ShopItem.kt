package com.example.shoplistapp.domain.entity

data class ShopItem(
    val id:Int = DEFAULT_ID,
    val productName: String,
    val productCount:Int,
    val isActive: Boolean = true
){

    companion object{
        private const val DEFAULT_ID = 0
    }
}