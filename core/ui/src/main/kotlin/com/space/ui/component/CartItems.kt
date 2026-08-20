package com.space.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.space.foodgo.core.ui.R
import com.space.ui.theme.FoodGoAppTheme
import com.space.ui.theme.FoodGoAppTheme.colors
import com.space.ui.theme.Radius
import com.space.ui.theme.Sizing
import com.space.ui.theme.Spacing
import com.space.ui.theme.TextSizing

@Composable
fun MenuItemGrid(
    items: List<MenuItemUiModel>,
    modifier: Modifier = Modifier,
    onAddClicked: (MenuItemUiModel) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier,
        contentPadding = PaddingValues(Spacing.spacing16),
        horizontalArrangement = Arrangement.spacedBy(Spacing.spacing12),
        verticalArrangement = Arrangement.spacedBy(Spacing.spacing12)
    ) {
        items(items, key = { it.id }) { item ->
            MenuItemCard(
                item = item,
                onAddClicked = { onAddClicked(item) }
            )
        }
    }
}

data class MenuItemUiModel(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val imageRes: Int,
    val type: FoodFilter,
    val isInCart: Boolean
)

@Composable
private fun MenuItemCard(
    item: MenuItemUiModel,
    onAddClicked: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(Radius.radius12)
            .background(colors.backgroundSecondary)
    ) {
        Image(
            painter = painterResource(item.imageRes),
            contentDescription = item.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(Sizing.size120)
                .clip(Radius.radius12)
        )

        Column(modifier = Modifier.padding(Spacing.spacing12)) {
            Text(
                text = item.name,
                fontSize = TextSizing.size16,
                fontWeight = FontWeight.SemiBold,
                color = colors.textPrimary
            )
            Text(
                text = item.description,
                fontSize = TextSizing.size12,
                color = colors.textSecondary,
                maxLines = 2
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = Spacing.spacing8),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "₾ ${"%.2f".format(item.price)}",
                    fontSize = TextSizing.size10,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.textPrimary
                )
                AddButton(
                    isInCart = item.isInCart,
                    onClick = onAddClicked
                )
            }
        }
    }
}

@Composable
private fun AddButton(
    isInCart: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .clip(Radius.radius4)
            .background(if (isInCart) Color.Transparent else colors.darkBackground)
            .clickable(onClick = onClick)
            .padding(horizontal = Spacing.spacing12)
    ) {
        Text(
            text = if (isInCart) "Added ✓" else "Add +",
            color = if (isInCart) colors.buttonTextSelected else colors.buttonTextUnselected,
            fontSize = TextSizing.size12,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
@Preview
private fun MenuItemGridPreview() {
    FoodGoAppTheme {
        MenuItemGrid(
            items = listOf(
                MenuItemUiModel(
                    id = "1",
                    name = "Margherita",
                    description = "Classic tomato & mozzarella",
                    price = 14.50,
                    imageRes = R.drawable.pizza,
                    type = FoodFilter.PIZZA,
                    isInCart = true
                ),
                MenuItemUiModel(
                    id = "2",
                    name = "Pepperoni",
                    description = "Spicy pepperoni with cheese",
                    price = 17.00,
                    type = FoodFilter.PIZZA,
                    imageRes = R.drawable.pizza,
                    isInCart = false
                )
            )
        ) { }
    }
}