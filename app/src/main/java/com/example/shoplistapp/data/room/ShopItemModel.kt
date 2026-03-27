package com.example.shoplistapp.data.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "shop_item")
class ShopItemModel(
    @PrimaryKey(autoGenerate = true)
    val id:Int,
    val productName: String,
    val productCount:Int,
    val isActive: Boolean
) {
}