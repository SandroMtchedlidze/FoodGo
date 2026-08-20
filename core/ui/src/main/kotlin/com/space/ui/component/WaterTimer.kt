package com.space.ui.component

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.space.ui.theme.Colors
import com.space.ui.theme.FoodGoAppTheme
import com.space.ui.theme.FoodGoAppTheme.colors
import com.space.ui.theme.Sizing
import com.space.ui.theme.TextSizing
import kotlin.math.PI
import kotlin.math.sin

@Composable
fun WaterTimerView(
    progress: Float,
    label: String,
    sublabel: String,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 1000, easing = LinearEasing),
        label = "waterLevel"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "wavePhase")
    val wavePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = LinearEasing)
        ),
        label = "wavePhase"
    )

    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(colors.darkBackground)
            .border(Sizing.size2, colors.backgroundSecondary, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val waterTopY = size.height * (1f - animatedProgress)
            val amplitude = 6.dp.toPx()
            val waveLength = size.width

            val path = Path().apply {
                moveTo(0f, waterTopY)
                var x = 0f
                while (x <= size.width) {
                    val angle = (x / waveLength) * 2 * PI + wavePhase
                    val y = waterTopY + sin(angle).toFloat() * amplitude
                    lineTo(x, y)
                    x += 4f
                }
                lineTo(size.width, size.height)
                lineTo(0f, size.height)
                close()
            }
            drawPath(path = path, color = Colors.ButtonBackground)
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = label,
                color = colors.white,
                fontSize = TextSizing.size32,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = sublabel,
                color = colors.white.copy(alpha = 0.8f),
                fontSize = TextSizing.size12
            )
        }
    }
}

@Composable
@Preview
private fun WaterTimerViewPreview() {
    FoodGoAppTheme {
        WaterTimerView(
            progress = 0.85f,
            label = "0:13",
            sublabel = "min",
            modifier = Modifier.size(220.dp)
        )
    }
}