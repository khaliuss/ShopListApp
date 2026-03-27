package com.example.shoplistapp.presentation.recyclerview

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.shoplistapp.R

class ShopItemViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {

    val productName =  itemView.findViewById<TextView>(R.id.product_name)
    val productCount =  itemView.findViewById<TextView>(R.id.product_count)

}