package com.example.shoplistapp.presentation.recyclerview

import androidx.recyclerview.widget.DiffUtil
import com.example.shoplistapp.domain.entity.ShopItem

class ShopItemDiffCallbacks : DiffUtil.ItemCallback<ShopItem>() {

    override fun areItemsTheSame(
        oldItem: ShopItem,
        newItem: ShopItem
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: ShopItem,
        newItem: ShopItem
    ): Boolean {
        return oldItem == newItem
    }


}