package com.space.data.local.di

import androidx.room.Room
import com.space.data.local.AppDataBase
import com.space.data.local.mapper.CartItemMapper
import com.space.data.local.repository.CartRepositoryImpl
import com.space.domain.repository.CartRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDataBase::class.java,
            "app_database"
        ).build()
    }
    single { get<AppDataBase>().cartDao }
}