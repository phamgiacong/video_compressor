package com.cenzstudio.baseproject.ui.component

import android.os.SystemClock
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Indication
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role

const val DEFAULT_CLICK_DEBOUNCE_MS = 500L
const val DEFAULT_PRESSED_SCALE = 0.96f

/**
 * Remembers a click handler that ignores rapid duplicate taps within [debounceMs].
 */
@Composable
fun rememberSingleClick(
    debounceMs: Long = DEFAULT_CLICK_DEBOUNCE_MS,
    onClick: () -> Unit,
): () -> Unit {
    val lastClickTime = remember { longArrayOf(0L) }
    return remember(debounceMs, onClick) {
        {
            val now = SystemClock.elapsedRealtime()
            if (now - lastClickTime[0] >= debounceMs) {
                lastClickTime[0] = now
                onClick()
            }
        }
    }
}

/**
 * Applies a spring scale-down animation while [interactionSource] is pressed.
 */
fun Modifier.pressScale(
    interactionSource: InteractionSource,
    enabled: Boolean = true,
    pressedScale: Float = DEFAULT_PRESSED_SCALE,
): Modifier = composed {
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (enabled && isPressed) pressedScale else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "pressScale",
    )
    graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}

/**
 * Clickable modifier with duplicate-click protection and optional spring press-scale animation.
 */
fun Modifier.singleClickable(
    enabled: Boolean = true,
    debounceMs: Long = DEFAULT_CLICK_DEBOUNCE_MS,
    withScaleEffect: Boolean = true,
    pressedScale: Float = DEFAULT_PRESSED_SCALE,
    role: Role? = null,
    indication: Indication? = null,
    onClick: () -> Unit,
): Modifier = composed {
    val interactionSource = remember { MutableInteractionSource() }
    val debouncedClick = rememberSingleClick(debounceMs = debounceMs, onClick = onClick)
    val resolvedIndication = indication ?: LocalIndication.current

    val base = if (withScaleEffect) {
        this.pressScale(
            interactionSource = interactionSource,
            enabled = enabled,
            pressedScale = pressedScale,
        )
    } else {
        this
    }

    base.clickable(
        interactionSource = interactionSource,
        indication = resolvedIndication,
        enabled = enabled,
        role = role,
        onClick = debouncedClick,
    )
}
