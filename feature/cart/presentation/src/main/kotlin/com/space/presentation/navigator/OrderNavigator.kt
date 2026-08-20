package com.space.presentation.navigator

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.space.navigation.FeatureNavigationKey
import com.space.presentation.screen.timer.OrderTimerScreen
import kotlinx.serialization.Serializable

@Serializable
data object OrderScreenKey : FeatureNavigationKey

fun EntryProviderScope<NavKey>.orderEntry() {
    entry<OrderScreenKey> {
        OrderTimerScreen()
    }
}