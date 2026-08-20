package com.space.presentation.screen.timer


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.space.feature.cart.presentation.R
import com.space.presentation.BaseScreen
import com.space.presentation.contract.timer.OrderTimerState
import com.space.presentation.vm.timer.OrderTimerVm
import com.space.ui.component.WaterTimerView
import com.space.ui.theme.FoodGoAppTheme.colors
import com.space.ui.theme.Sizing
import com.space.ui.theme.Spacing
import com.space.ui.theme.TextSizing

@Composable
fun OrderTimerScreen() {
    BaseScreen(
        vmClass = OrderTimerVm::class
    ) { state, _ ->
        OrderTimerContent(state = state)
    }
}

@Composable
private fun OrderTimerContent(state: OrderTimerState) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = colors.background
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(R.string.preparing_your_order),
                color = colors.textSecondary,
                fontSize = TextSizing.size20,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = stringResource(R.string.estimated_delivery_time),
                color = colors.textSecondary,
                fontSize = TextSizing.size12,
                modifier = Modifier.padding(top = Spacing.spacing4)
            )

            WaterTimerView(
                progress = state.progress,
                label = state.timeLabel,
                sublabel = stringResource(R.string.min),
                modifier = Modifier
                    .padding(top = Spacing.spacing48)
                    .size(Sizing.size202)
            )
        }
    }
}