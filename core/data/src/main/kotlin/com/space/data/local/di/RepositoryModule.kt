package com.space.data.local.di

import com.space.data.local.mapper.CartItemMapper
import com.space.data.local.repository.CartRepositoryImpl
import com.space.domain.repository.CartRepository
import org.koin.dsl.module

val repositoryModule = module {
    single { CartItemMapper() }
    single<CartRepository> {
        CartRepositoryImpl(
            mapper = get(),
            dao = get()
        )
    }
}