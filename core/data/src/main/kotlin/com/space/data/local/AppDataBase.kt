package com.space.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.space.data.local.dao.CartDao
import com.space.data.local.entity.CartItemEntity

@Database(
    entities = [CartItemEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDataBase : RoomDatabase() {
    abstract val cartDao: CartDao
}