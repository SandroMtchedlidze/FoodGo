package com.space.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import com.space.foodgo.core.ui.R
import com.space.ui.theme.FoodGoAppTheme.colors
import com.space.ui.theme.Radius
import com.space.ui.theme.Sizing
import com.space.ui.theme.Spacing
import com.space.ui.theme.TextSizing

@Composable
fun CartItemRow(
    item: CartItemCardUi,
    modifier: Modifier = Modifier,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = Spacing.spacing12),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(item.imageRes),
            contentDescription = item.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(Sizing.size56)
                .clip(Radius.radius12)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = Spacing.spacing12)
        ) {
            Text(
                text = item.name,
                fontSize = TextSizing.size14,
                fontWeight = FontWeight.SemiBold,
                color = colors.textPrimary
            )
            Text(
                text = "₾${"%.2f".format(item.price)}",
                fontSize = TextSizing.size12,
                color = colors.textSecondary
            )
        }

        QuantityStepper(
            quantity = item.quantity,
            onIncrement = onIncrement,
            onDecrement = onDecrement
        )
    }
}

@Composable
private fun QuantityStepper(
    quantity: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {

    val maxQuantity = 10

    val isAtMax = quantity >= maxQuantity

    Row(
        modifier = Modifier
            .clip(Radius.Radius50)
            .border(Sizing.size1, colors.filterTextUnselected, Radius.Radius50)
            .padding(horizontal = Spacing.spacing8, vertical = Spacing.spacing6),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.spacing12)
    ) {
        if (quantity <= 1) {
            Icon(
                painter = painterResource(R.drawable.remove),
                contentDescription = "Remove item",
                tint = Color.Unspecified,
                modifier = Modifier
                    .size(Sizing.size16)
                    .clip(CircleShape)
                    .clickable(onClick = onDecrement)
            )
        } else {
            Text(
                text = "−",
                fontSize = TextSizing.size16,
                color = colors.textPrimary,
                modifier = Modifier.clickable(onClick = onDecrement)
            )
        }

        Text(
            text = quantity.toString(),
            fontSize = TextSizing.size14,
            fontWeight = FontWeight.SemiBold,
            color = colors.textPrimary
        )

        Text(
            text = "+",
            fontSize = TextSizing.size16,
            color = if (isAtMax) colors.filterTextUnselected else colors.textPrimary,
            modifier = Modifier.clickable(enabled = !isAtMax, onClick = onIncrement)
        )
    }
}

data class CartItemCardUi(
    val itemId: String,
    val name: String,
    val price: Double,
    val imageRes: Int,
    val quantity: Int
) {
    val subtotal: Double get() = price * quantity
}