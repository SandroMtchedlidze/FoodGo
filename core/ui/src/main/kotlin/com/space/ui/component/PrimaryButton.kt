package com.space.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.space.ui.theme.FoodGoAppTheme
import com.space.ui.theme.FoodGoAppTheme.colors
import com.space.ui.theme.Radius
import com.space.ui.theme.Spacing
import com.space.ui.theme.TextSizing

@Composable
fun PrimaryButton(
    text: String,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    fillWidth: Boolean = true,
    onClick: () -> Unit,
) {
    Box(
        modifier = modifier
            .then(if (fillWidth) Modifier.fillMaxWidth() else Modifier.wrapContentWidth())
            .clip(Radius.Radius50)
            .background(colors.buttonBackground)
            .alpha(if (enabled) 1f else 0.5f)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(vertical = Spacing.spacing14),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = colors.white,
            fontSize = TextSizing.size16,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
@Preview
private fun PrimaryButtonPreview() {
    FoodGoAppTheme {
        PrimaryButton(text = "Place Order", onClick = {})
    }
}

@Composable
@Preview
private fun PrimaryButtonDisabledPreview() {
    FoodGoAppTheme {
        PrimaryButton(text = "Place Order", onClick = {}, enabled = false)
    }
}