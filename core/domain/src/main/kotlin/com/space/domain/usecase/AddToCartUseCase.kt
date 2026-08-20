package com.space.domain.usecase

import com.space.domain.model.CartItem
import com.space.domain.repository.CartRepository

class AddToCartUseCase(
    private val repository: CartRepository
) {
    suspend operator fun invoke(item: CartItem) = repository.addOrIncrement(item)
}