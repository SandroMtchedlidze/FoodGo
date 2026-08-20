package com.space.domain.usecase

import com.space.domain.model.CartItem
import com.space.domain.repository.CartRepository
import kotlinx.coroutines.flow.Flow

class ObserveCartUseCase(
    private val repository: CartRepository
) {
    operator fun invoke(): Flow<List<CartItem>> = repository.observeCart()
}