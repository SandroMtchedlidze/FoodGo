package com.space.domain.repository

import com.space.domain.model.CartItem
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    fun observeCart(): Flow<List<CartItem>>
    suspend fun addOrIncrement(item: CartItem)
    suspend fun decrementOrRemove(itemId: String)
    suspend fun removeItem(itemId: String)
}