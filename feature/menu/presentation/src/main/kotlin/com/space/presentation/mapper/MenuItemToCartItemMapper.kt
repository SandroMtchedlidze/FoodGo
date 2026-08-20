package com.space.presentation.mapper

import com.space.domain.model.CartItem
import com.space.ui.component.MenuItemUiModel

class MenuItemToCartItemMapper {
    fun map(menuItemUi: MenuItemUiModel): CartItem {
        return CartItem(
            itemId = menuItemUi.id,
            name = menuItemUi.name,
            price = menuItemUi.price,
            imageRes = menuItemUi.imageRes,
            quantity = 1
        )
    }
}