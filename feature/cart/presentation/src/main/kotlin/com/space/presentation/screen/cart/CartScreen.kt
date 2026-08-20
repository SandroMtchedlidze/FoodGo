package com.space.presentation.screen.cart

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.space.feature.cart.presentation.R
import com.space.presentation.BaseScreen
import com.space.presentation.contract.cart.CartEvent
import com.space.presentation.contract.cart.CartState
import com.space.presentation.vm.cart.CartVm
import com.space.ui.component.CartItemRow
import com.space.ui.component.EmptyCartView
import com.space.ui.component.PrimaryButton
import com.space.ui.theme.FoodGoAppTheme.colors
import com.space.ui.theme.Radius
import com.space.ui.theme.Spacing
import com.space.ui.theme.TextSizing

@Composable
fun CartScreen() {
    BaseScreen(
        vmClass = CartVm::class
    ) { state, onEvent ->
        CartScreenContent(state = state, onEvent = onEvent)
    }
}


@Composable
private fun CartScreenContent(
    state: CartState,
    onEvent: (CartEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        CartTopBar(onBackClicked = { onEvent(CartEvent.OnBackClicked) })

        if (state.isEmpty) {
            EmptyCartView(
                onBrowseMenuClicked = { onEvent(CartEvent.OnBrowseMenuClicked) },
                modifier = Modifier.weight(1f)
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = Spacing.spacing16)
            ) {
                items(state.items, key = { it.itemId }) { item ->
                    CartItemRow(
                        item = item,
                        onIncrement = { onEvent(CartEvent.OnIncrement(item.itemId)) },
                        onDecrement = { onEvent(CartEvent.OnDecrement(item.itemId)) }
                    )
                }
            }

            CartSummary(
                total = state.total,
                onPlaceOrderClicked = { onEvent(CartEvent.OnPlaceOrderClicked) }
            )
        }
    }
}

@Composable
private fun CartTopBar(onBackClicked: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(Spacing.spacing16),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(R.drawable.back),
            contentDescription = null,
            tint = colors.textPrimary,
            modifier = Modifier.clickable(onClick = onBackClicked)
        )
        Text(
            text = stringResource(R.string.my_cart),
            fontSize = TextSizing.size20,
            fontWeight = FontWeight.Bold,
            color = colors.textPrimary,
            modifier = Modifier.padding(start = Spacing.spacing8)
        )
    }
}

@Composable
private fun CartSummary(
    total: Double,
    onPlaceOrderClicked: () -> Unit
) {
    Column(modifier = Modifier.padding(Spacing.spacing16)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(Radius.radius12)
                .background(colors.backgroundSecondary)
                .padding(Spacing.spacing16),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.total),
                fontSize = TextSizing.size14,
                color = colors.textSecondary
            )
            Text(
                text = "₾${"%.2f".format(total)}",
                fontSize = TextSizing.size16,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
        }

        PrimaryButton(
            text = stringResource(R.string.place_order),
            onClick = onPlaceOrderClicked,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = Spacing.spacing12)
        )
    }
}
