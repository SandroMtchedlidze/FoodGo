package com.space.presentation.navigator

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.space.api.CartFeatureKey
import com.space.presentation.screen.cart.CartScreen

fun EntryProviderScope<NavKey>.cartEntry() {
    entry<CartFeatureKey> {
        CartScreen()
    }
}