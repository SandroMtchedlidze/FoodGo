package com.space.data.local.entity

import androidx.annotation.DrawableRes
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItemEntity(
    @PrimaryKey val itemId: String,
    val name: String,
    val price: Double,
    @DrawableRes val imageRes: Int?,
    val quantity: Int
)