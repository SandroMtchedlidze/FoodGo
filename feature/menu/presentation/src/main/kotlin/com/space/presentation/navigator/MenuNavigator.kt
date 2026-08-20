package com.space.presentation.navigator

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.space.api.MenuFeatureKey
import com.space.presentation.screen.MenuScreen

fun EntryProviderScope<NavKey>.menuEntry() {
    entry<MenuFeatureKey> {
        MenuScreen()
    }
}