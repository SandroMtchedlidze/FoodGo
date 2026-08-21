package com.space.presentation.model

import com.space.foodgo.core.ui.R
import com.space.ui.component.FoodFilter
import com.space.ui.component.MenuItemUiModel


object StaticMenuDataSource {
    fun getMenuItems(): List<MenuItemUiModel> = listOf(
        MenuItemUiModel(
            id = "margherita",
            name = "Margherita",
            description = "Classic tomato & mozzarella",
            price = 14.50,
            imageRes = R.drawable.pizza,
            type = FoodFilter.PIZZA,
            isInCart = false
        ),
        MenuItemUiModel(
            id = "pepperoni",
            name = "Pepperoni",
            description = "Spicy pepperoni with cheese",
            price = 17.00,
            imageRes = R.drawable.pizza,
            type = FoodFilter.PIZZA,
            isInCart = false
        ),
        MenuItemUiModel(
            id = "caesar_salad",
            name = "Caesar Salad",
            description = "Romaine, croutons, parmesan",
            price = 10.00,
            imageRes = R.drawable.salad,
            type = FoodFilter.SALADS,
            isInCart = false
        ),
        MenuItemUiModel(
            id = "coca_cola2",
            name = "Coca Cola",
            description = "330ml can",
            price = 3.00,
            imageRes = R.drawable.drink,
            type = FoodFilter.DRINKS,
            isInCart = false
        ),
        MenuItemUiModel(
            id = "coca_cola1",
            name = "Coca Cola",
            description = "330ml can",
            price = 3.00,
            imageRes = R.drawable.drink,
            type = FoodFilter.DRINKS,
            isInCart = false
        ),
        MenuItemUiModel(
            id = "caesar_salad1",
            name = "Caesar Salad",
            description = "Romaine, croutons, parmesan",
            price = 10.00,
            imageRes = R.drawable.salad,
            type = FoodFilter.SALADS,
            isInCart = false
        )
    )
}