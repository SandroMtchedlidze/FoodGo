package com.space.presentation.contract

import com.space.presentation.UiEvent
import com.space.ui.component.FoodFilter
import com.space.ui.component.MenuItemUiModel

sealed interface MenuEvent : UiEvent {
    data class OnFilterSelected(val filter: FoodFilter) : MenuEvent
    data class OnAddClicked(val item: MenuItemUiModel) : MenuEvent
    data object OnCartClicked : MenuEvent
}