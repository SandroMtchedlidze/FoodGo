package com.space.presentation.manager

import com.space.ui.component.FoodFilter
import com.space.ui.component.MenuItemUiModel

class FilterManager {
    operator fun invoke(items: List<MenuItemUiModel>, filter: FoodFilter): List<MenuItemUiModel> {
        return if (filter == FoodFilter.ALL) {
            items
        } else {
            items.filter { it.type == filter }
        }
    }
}