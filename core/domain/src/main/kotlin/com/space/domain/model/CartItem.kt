package com.space.domain.model

data class CartItem(
    val itemId: String,
    val name: String,
    val price: Double,
    val imageRes: Int?,
    val quantity: Int
) {
    val subtotal: Double get() = price * quantity
}
