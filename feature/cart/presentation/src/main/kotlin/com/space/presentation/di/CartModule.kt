package com.space.presentation.di

import com.space.presentation.mapper.CartItemMapper
import com.space.presentation.vm.cart.CartVm
import com.space.presentation.vm.timer.OrderTimerVm
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val cartModule = module {
    single { CartItemMapper() }
    viewModel {
        CartVm(
            mapper = get(),
            observeCartUseCase = get(),
            addToCartUseCase = get(),
            decrementFromCartUseCase = get(),
        )
    }
    viewModel { OrderTimerVm() }
}