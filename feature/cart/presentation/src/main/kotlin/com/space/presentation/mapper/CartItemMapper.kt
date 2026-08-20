package com.space.presentation.mapper

import com.space.domain.model.CartItem
import com.space.ui.component.CartItemCardUi

class CartItemMapper(
) {
    fun mapToUi(domain: CartItem): CartItemCardUi {
        return CartItemCardUi(
            itemId = domain.itemId,
            name = domain.name,
            price = domain.price,
            imageRes = domain.imageRes,
            quantity = domain.quantity
        )
    }

    fun mapToUiList(domainItems: List<CartItem>): List<CartItemCardUi> {
        return domainItems.map { mapToUi(it) }
    }

    fun mapToDomain(ui: CartItemCardUi): CartItem {
        return CartItem(
            itemId = ui.itemId,
            name = ui.name,
            price = ui.price,
            imageRes = ui.imageRes,
            quantity = ui.quantity
        )
    }
}