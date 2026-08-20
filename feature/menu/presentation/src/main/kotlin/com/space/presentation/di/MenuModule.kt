package com.space.presentation.di

import com.space.presentation.manager.FilterManager
import com.space.presentation.mapper.MenuItemToCartItemMapper
import com.space.presentation.vm.MenuVm
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val menuModule = module {
    single { MenuItemToCartItemMapper() }
    single { FilterManager() }
    viewModel {
        MenuVm(
            get(),
            get(),
            get(),
            get()
        )
    }
}