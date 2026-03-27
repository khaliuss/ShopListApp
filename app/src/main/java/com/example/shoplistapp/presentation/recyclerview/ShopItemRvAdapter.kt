package com.example.shoplistapp.presentation.recyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.shoplistapp.R
import com.example.shoplistapp.domain.entity.ShopItem

class ShopItemRvAdapter : ListAdapter<ShopItem,ShopItemViewHolder>(ShopItemDiffCallbacks()) {

    var onLongClick: ((shopId: ShopItem)-> Unit)? = null

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ShopItemViewHolder {

        val resId = when (viewType) {
            ENABLE -> R.layout.enable_shop_item
            DISABLE -> R.layout.disable_shop_item
            else -> throw RuntimeException("viewType unknown")
        }

        val view = LayoutInflater.from(parent.context).inflate(resId, parent, false)

        return ShopItemViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ShopItemViewHolder,
        position: Int
    ) {
        val shopItem = getItem(position)
        holder.productName.text = shopItem.productName
        holder.productCount.text = shopItem.productCount.toString()

        holder.itemView.setOnLongClickListener {
            onLongClick?.invoke(shopItem)
            true
        }
    }

    override fun getItemViewType(position: Int) =
        if (getItem(position).isActive) {
            ENABLE
        } else {
            DISABLE
        }


    companion object{
        private const val ENABLE = 1
        private const val DISABLE = -1
    }
}