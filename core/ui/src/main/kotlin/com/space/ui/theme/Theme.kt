package com.space.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

data class FoodGoAppColors(
    val primaryBlue: Color,
    val badgeRed: Color,
    val addedGreenText: Color,
    val addedGreenBg: Color,
    val backgroundSecondary: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val bgScreen: Color,
    val cardBg: Color,
    val borderNeutral: Color,
    val white: Color,
    val darkBackground: Color,
    val buttonTextSelected: Color,
    val buttonTextUnselected: Color,
    val filterTextUnselected: Color,
    val background: Color,
    val itemCountBackground: Color,
    val buttonBackground: Color
)

val LightFoodGoColors = FoodGoAppColors(
    primaryBlue = Colors.PrimaryBlue,
    badgeRed = Colors.BadgeRed,
    addedGreenText = Colors.AddedGreenText,
    addedGreenBg = Colors.AddedGreenBg,
    textPrimary = Colors.TextPrimary,
    textSecondary = Colors.TextSecondary,
    bgScreen = Colors.BgScreen,
    cardBg = Colors.CardBg,
    borderNeutral = Colors.BorderNeutral,
    white = Colors.White,
    backgroundSecondary = Colors.BackgroundSecondary,
    darkBackground = Colors.DarkBackground,
    buttonTextSelected = Colors.ButtonTextSelected,
    buttonTextUnselected = Colors.ButtonTextUnselected,
    filterTextUnselected = Colors.FilterTextUnselected,
    background = Colors.Background,
    itemCountBackground = Colors.ItemCountBackground,
    buttonBackground = Colors.ButtonBackground
)


data class FoodGoAppTypography(
    val labelSmall: TextStyle,
    val labelMedium: TextStyle,
    val titleLarge: TextStyle,
    val titleMedium: TextStyle,
    val bodyMedium: TextStyle,
    val headlineSmall: TextStyle
)

val FoodGoTypography = FoodGoAppTypography(
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = TextSizing.size10,
        lineHeight = TextSizing.size13
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = TextSizing.size12,
        lineHeight = TextSizing.size16
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = TextSizing.size20,
        lineHeight = TextSizing.size26
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = TextSizing.size16,
        lineHeight = TextSizing.size20
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = TextSizing.size14,
        lineHeight = TextSizing.size18
    ),
    headlineSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = TextSizing.size18,
        lineHeight = TextSizing.size18
    )
)

val LocalFoodGoTypography = staticCompositionLocalOf<FoodGoAppTypography> {
    error("No foodGoAppTypography provided")
}

val LocalFoodGoColors = staticCompositionLocalOf<FoodGoAppColors> {
    error("No foodGoColors provided")
}

object FoodGoAppTheme {
    val colors: FoodGoAppColors @Composable get() = LocalFoodGoColors.current
    val typo: FoodGoAppTypography @Composable get() = LocalFoodGoTypography.current
}

@Composable
fun FoodGoAppTheme(
    content: @Composable () -> Unit
) {
    val foodGoColors = LightFoodGoColors
    val foodGoTypography = FoodGoTypography
    CompositionLocalProvider(
        LocalFoodGoColors provides foodGoColors,
        LocalFoodGoTypography provides FoodGoTypography
    ) {
        MaterialTheme(content = content)
    }
}