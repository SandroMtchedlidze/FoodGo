package com.space.data.local.mapper

import com.space.data.local.entity.CartItemEntity
import com.space.domain.model.CartItem

class CartItemMapper {
    fun mapToDomain(cartItemEntity: CartItemEntity): CartItem {
        return CartItem(
            itemId = cartItemEntity.itemId,
            name = cartItemEntity.name,
            price = cartItemEntity.price,
            imageRes = cartItemEntity.imageRes,
            quantity = cartItemEntity.quantity
        )
    }

    fun mapToEntity(cartItem: CartItem): CartItemEntity {
        return CartItemEntity(
            itemId = cartItem.itemId,
            name = cartItem.name,
            price = cartItem.price,
            imageRes = cartItem.imageRes,
            quantity = cartItem.quantity
        )
    }
}