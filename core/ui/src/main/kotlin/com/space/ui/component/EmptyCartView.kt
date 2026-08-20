package com.space.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.space.foodgo.core.ui.R
import com.space.ui.theme.FoodGoAppTheme
import com.space.ui.theme.FoodGoAppTheme.colors
import com.space.ui.theme.Sizing
import com.space.ui.theme.Spacing
import com.space.ui.theme.TextSizing

@Composable
fun EmptyCartView(
    onBrowseMenuClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(R.drawable.emptycart),
            contentDescription = null,
            modifier = Modifier.size(Sizing.size96)
        )
        Text(
            text = "Your cart is empty",
            fontSize = TextSizing.size14,
            color = colors.textSecondary,
            modifier = Modifier.padding(top = Spacing.spacing16)
        )
        PrimaryButton(
            text = "Browse Menu",
            onClick = onBrowseMenuClicked,
            modifier = Modifier.padding(top = Spacing.spacing20)
        )
    }
}

@Composable
@Preview
private fun EmptyCartViewPreview() {
    FoodGoAppTheme{
        EmptyCartView(
            modifier = Modifier,
            onBrowseMenuClicked = {}
        )
    }
}