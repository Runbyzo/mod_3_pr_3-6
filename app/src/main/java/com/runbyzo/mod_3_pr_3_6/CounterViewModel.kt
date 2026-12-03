package com.runbyzo.mod_3_pr_3_6

import androidx.lifecycle.ViewModel
import androidx.lifecycle.SavedStateHandle
import kotlinx.coroutines.flow.StateFlow

class CounterViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    companion object {
        private const val COUNTER_KEY = "counter"
    }

    val counter: StateFlow<Int> =
        savedStateHandle.getStateFlow(COUNTER_KEY, 0)

    fun incrementCounter() {
        savedStateHandle[COUNTER_KEY] = counter.value + 1
    }
}