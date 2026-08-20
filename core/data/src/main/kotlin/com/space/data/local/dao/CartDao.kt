package com.space.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.space.data.local.entity.CartItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    @Query("SELECT * FROM cart_items")
    fun observeCartItems(): Flow<List<CartItemEntity>>

    @Query("SELECT * FROM cart_items WHERE itemId = :itemId")
    suspend fun getItem(itemId: String): CartItemEntity?

    @Insert
    suspend fun addItem(item: CartItemEntity)

    @Query("UPDATE cart_items SET quantity = quantity + 1 WHERE itemId =:itemId " +
            "AND quantity < :maxQuantity")
    suspend fun increment(itemId: String, maxQuantity:Int)

    @Query("UPDATE cart_items SET quantity = quantity - 1 WHERE itemId =:itemId ")
    suspend fun decrement(itemId: String)

    @Query("DELETE FROM cart_items WHERE itemId = :itemId")
    suspend fun delete(itemId: String)
}