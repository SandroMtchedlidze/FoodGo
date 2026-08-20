package com.space.presentation.vm.timer

import androidx.lifecycle.viewModelScope
import com.space.presentation.BaseVm
import com.space.presentation.contract.timer.OrderTimerEvent
import com.space.presentation.contract.timer.OrderTimerState
import com.space.presentation.contract.timer.OrderTimerState.Companion.TOTAL_SECONDS
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

class OrderTimerVm : BaseVm<OrderTimerState, OrderTimerEvent>(OrderTimerState()) {

    init {
        startCountDown()
    }
    override fun onEvent(event: OrderTimerEvent) {

    }

    private fun startCountDown() {
        viewModelScope.launch {
            for (remaining in TOTAL_SECONDS downTo 0) {
                updateState {
                    copy(
                        secondsRemaining = remaining
                    )
                }
                if (remaining == 0) {
                    return@launch
                }
                delay(1000.milliseconds)
            }
        }
    }
}