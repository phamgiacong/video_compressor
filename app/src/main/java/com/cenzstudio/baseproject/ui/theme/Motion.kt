package com.cenzstudio.baseproject.ui.theme

import androidx.compose.animation.core.tween

object AppMotion {
    const val SHORT_DURATION_MS = 180
    const val MEDIUM_DURATION_MS = 300
    fun <T> defaultTween() = tween<T>(durationMillis = MEDIUM_DURATION_MS)
}
