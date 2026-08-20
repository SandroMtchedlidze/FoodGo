package com.space.presentation.contract

import com.space.presentation.UiState
import com.space.ui.component.FoodFilter
import com.space.ui.component.MenuItemUiModel

data class MenuState(
    val allItems: List<MenuItemUiModel> = emptyList(),
    val selectedFilter: FoodFilter = FoodFilter.ALL,
    val filteredItems: List<MenuItemUiModel> = emptyList(),
    val cartItemCount: Int = 0
) : UiState
