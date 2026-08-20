package com.space.presentation.vm

import androidx.lifecycle.viewModelScope
import com.space.api.CartFeatureKey
import com.space.domain.usecase.AddToCartUseCase
import com.space.domain.usecase.ObserveCartUseCase
import com.space.presentation.BaseVm
import com.space.presentation.contract.MenuEvent
import com.space.presentation.contract.MenuState
import com.space.presentation.manager.FilterManager
import com.space.presentation.mapper.MenuItemToCartItemMapper
import com.space.presentation.model.StaticMenuDataSource
import com.space.ui.component.FoodFilter
import com.space.ui.component.MenuItemUiModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class MenuVm(
    private val observeCartUseCase: ObserveCartUseCase,
    private val addToCartUseCase: AddToCartUseCase,
    private val filterManager: FilterManager,
    private val mapper: MenuItemToCartItemMapper
) : BaseVm<MenuState, MenuEvent>(MenuState()) {

    private val staticItems = StaticMenuDataSource.getMenuItems()

    init {
        updateState {
            copy(
                allItems = staticItems,
                filteredItems = filterManager(staticItems, selectedFilter)
            )
        }
        observeCart()
    }

    override fun onEvent(event: MenuEvent) {
        when (event) {
            is MenuEvent.OnCartClicked -> {
                globalNavigator { push(CartFeatureKey) }
            }

            is MenuEvent.OnAddClicked -> onAddClicked(event.item)
            is MenuEvent.OnFilterSelected -> onFilterSelected(event.filter)
        }
    }

    private fun onFilterSelected(filter: FoodFilter) {
        updateState {
            copy(
                selectedFilter = filter,
                filteredItems = filterManager(allItems, filter)
            )
        }
    }


    private fun observeCart() {
        observeCartUseCase().onEach { cartItems ->
            val cartIds = cartItems.map { it.itemId }.toSet()
            val updatedItems = staticItems.map { it.copy(isInCart = it.id in cartIds) }
            updateState {
                copy(
                    allItems = updatedItems,
                    filteredItems = filterManager(updatedItems, selectedFilter),
                    cartItemCount = cartItems.size
                )
            }
        }.launchIn(viewModelScope)
    }

    private fun onAddClicked(item: MenuItemUiModel) {
        viewModelScope.launch {
            addToCartUseCase(mapper.map(item))
        }
    }
}