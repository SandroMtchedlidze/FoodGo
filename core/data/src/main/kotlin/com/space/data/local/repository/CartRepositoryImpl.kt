package com.space.data.local.repository

import com.space.data.local.dao.CartDao
import com.space.data.local.mapper.CartItemMapper
import com.space.domain.repository.CartRepository
import com.space.domain.model.CartItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CartRepositoryImpl(
    private val dao: CartDao,
    private val mapper: CartItemMapper
) : CartRepository {
    companion object {
        private const val MAX_QUANTITY = 10
    }

    override fun observeCart(): Flow<List<CartItem>> =
        dao.observeCartItems().map { entities -> entities.map { mapper.mapToDomain(it) } }

    override suspend fun addOrIncrement(item: CartItem) {
        val existing = dao.getItem(item.itemId)
        if (existing == null) {
            dao.addItem(mapper.mapToEntity(item))
        } else if (existing.quantity < MAX_QUANTITY) {
            dao.increment(item.itemId, MAX_QUANTITY)
        }
    }

    override suspend fun decrementOrRemove(itemId: String) {
        val existing = dao.getItem(itemId) ?: return
        if (existing.quantity <= 1) {
            dao.delete(itemId)
        } else {
            dao.decrement(itemId)
        }
    }

    override suspend fun removeItem(itemId: String) {
        dao.delete(itemId)
    }
}