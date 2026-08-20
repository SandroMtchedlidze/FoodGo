package com.space.domain.usecase

import com.space.domain.repository.CartRepository

class RemoveFromCartUseCase(
    private val repository: CartRepository
) {
    suspend operator fun invoke(itemId: String) = repository.removeItem(itemId)
}