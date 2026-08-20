package com.space.presentation.contract.cart

import com.space.presentation.UiState
import com.space.ui.component.CartItemCardUi

data class CartState(
    val items: List<CartItemCardUi> = emptyList(),
    val total: Double = 0.0,
) : UiState {
    val isEmpty: Boolean get() = items.isEmpty()
}