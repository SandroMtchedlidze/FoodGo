package com.space.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.space.feature.menu.presentation.R
import com.space.presentation.BaseScreen
import com.space.presentation.contract.MenuEvent
import com.space.presentation.contract.MenuState
import com.space.presentation.vm.MenuVm
import com.space.ui.component.FoodFilterRow
import com.space.ui.component.MenuItemGrid
import com.space.ui.theme.FoodGoAppTheme.colors
import com.space.ui.theme.FoodGoAppTheme.typo
import com.space.ui.theme.Sizing
import com.space.ui.theme.Spacing
import com.space.ui.theme.TextSizing

@Composable
fun MenuScreen() {
    BaseScreen(
        vmClass = MenuVm::class,
    ) { state, onEvent ->
        MenuScreenContent(state = state, onEvent = onEvent)
    }
}

@Composable
private fun MenuScreenContent(
    state: MenuState,
    onEvent: (MenuEvent) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ) {
        MenuTopBar(
            cartItemCount = state.cartItemCount,
            onCartClicked = { onEvent(MenuEvent.OnCartClicked) }
        )

        FoodFilterRow(
            selected = state.selectedFilter,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = Spacing.spacing12),
            onFilterSelected = { onEvent(MenuEvent.OnFilterSelected(it)) }
        )
        Spacer(Modifier.height(Sizing.size8))
        MenuItemGrid(
            items = state.filteredItems,
            modifier = Modifier.fillMaxSize(),
            onAddClicked = { onEvent(MenuEvent.OnAddClicked(it)) }
        )
    }

}

@Composable
private fun MenuTopBar(
    cartItemCount: Int,
    onCartClicked: () -> Unit
) {
    Spacer(Modifier.height(Sizing.size20))
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.spacing16),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column {
            Text(
                text = stringResource(R.string.foodgo),
                fontSize = TextSizing.size24,
                fontWeight = FontWeight.Bold,
                color = colors.textPrimary
            )
            Text(
                text = stringResource(R.string.what_would_you_like_to_eat),
                fontSize = TextSizing.size14,
                color = colors.textSecondary,
                modifier = Modifier.padding(top = Spacing.spacing4)
            )
        }
        CartIconWithBadge(
            count = cartItemCount,
            onClick = onCartClicked
        )
    }
}

@Composable
private fun CartIconWithBadge(
    count: Int,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(Spacing.spacing4)
    ) {

        if (count > 0) {
            Icon(
                painter = painterResource(R.drawable.cart),
                contentDescription = null,
                tint = colors.textPrimary,
                modifier = Modifier.size(Sizing.size28)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(Sizing.size16)
                    .clip(androidx.compose.foundation.shape.CircleShape)
                    .background(colors.itemCountBackground),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = count.toString(),
                    color = colors.white,
                    style = typo.bodyMedium.copy(fontSize = TextSizing.size6)
                )
            }
        }
    }
}