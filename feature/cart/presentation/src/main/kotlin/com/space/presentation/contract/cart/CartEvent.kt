package com.space.presentation.contract.cart

import com.space.presentation.UiEvent

sealed interface CartEvent : UiEvent {
    data class OnIncrement(val itemId: String) : CartEvent
    data class OnDecrement(val itemId: String) : CartEvent
    data object OnBackClicked : CartEvent
    data object OnBrowseMenuClicked : CartEvent
    data object OnPlaceOrderClicked : CartEvent
}