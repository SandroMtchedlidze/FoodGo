package com.space.data.local.di

import com.space.domain.usecase.AddToCartUseCase
import com.space.domain.usecase.DecrementFromCartUseCase
import com.space.domain.usecase.ObserveCartUseCase
import com.space.domain.usecase.RemoveFromCartUseCase
import org.koin.dsl.module

val useCaseModule = module {
    single { AddToCartUseCase(repository = get()) }
    single { DecrementFromCartUseCase(repository = get()) }
    single { ObserveCartUseCase(repository = get()) }
    single { RemoveFromCartUseCase(repository = get()) }
}