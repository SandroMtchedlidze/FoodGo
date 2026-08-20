package com.space.presentation.vm.cart

import androidx.lifecycle.viewModelScope
import com.space.domain.usecase.AddToCartUseCase
import com.space.domain.usecase.DecrementFromCartUseCase
import com.space.domain.usecase.ObserveCartUseCase
import com.space.presentation.BaseVm
import com.space.presentation.contract.cart.CartEvent
import com.space.presentation.contract.cart.CartState
import com.space.presentation.mapper.CartItemMapper
import com.space.presentation.navigator.OrderScreenKey
import com.space.ui.component.CartItemCardUi
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class CartVm(
    private val observeCartUseCase: ObserveCartUseCase,
    private val addToCartUseCase: AddToCartUseCase,
    private val decrementFromCartUseCase: DecrementFromCartUseCase,
    private val mapper: CartItemMapper
) : BaseVm<CartState, CartEvent>(CartState()) {

    private var currentItems: List<CartItemCardUi> = emptyList()

    init {
        observeCartUseCase().onEach { items ->
            currentItems = items.map { mapper.mapToUi(it) }
            updateState {
                copy(
                    items = currentItems,
                    total = items.sumOf { it.quantity * it.price }
                )
            }

        }.launchIn(viewModelScope)
    }

    override fun onEvent(event: CartEvent) {
        when (event) {
            is CartEvent.OnIncrement -> onIncrement(event.itemId)
            is CartEvent.OnDecrement -> onDecrement(event.itemId)
            CartEvent.OnBackClicked -> globalNavigator { pop() }
            CartEvent.OnBrowseMenuClicked -> globalNavigator { pop() }
            CartEvent.OnPlaceOrderClicked -> onPlaceOrder()
        }
    }

    private fun onIncrement(itemId: String) {
        val item = currentItems.find { it.itemId == itemId } ?: return
        viewModelScope.launch { addToCartUseCase(mapper.mapToDomain(item)) }
    }

    private fun onDecrement(itemId: String) {
        viewModelScope.launch { decrementFromCartUseCase(itemId) }
    }

    private fun onPlaceOrder() {
        globalNavigator { push(OrderScreenKey) }
    }
}