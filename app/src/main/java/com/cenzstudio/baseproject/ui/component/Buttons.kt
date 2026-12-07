package com.cenzstudio.baseproject.ui.component

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.dimensionResource

@Composable
fun AppPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    debounceMs: Long = DEFAULT_CLICK_DEBOUNCE_MS,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val singleClick = rememberSingleClick(debounceMs = debounceMs, onClick = onClick)

    Button(
        onClick = singleClick,
        enabled = enabled,
        interactionSource = interactionSource,
        modifier = modifier
            .fillMaxWidth()
            .height(dimensionResource(com.intuit.sdp.R.dimen._40sdp))
            .pressScale(interactionSource = interactionSource, enabled = enabled),
        shape = RoundedCornerShape(dimensionResource(com.intuit.sdp.R.dimen._10sdp)),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
        ),
    ) {
        Text(text = text)
    }
}

@Composable
fun AppSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    debounceMs: Long = DEFAULT_CLICK_DEBOUNCE_MS,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val singleClick = rememberSingleClick(debounceMs = debounceMs, onClick = onClick)

    OutlinedButton(
        onClick = singleClick,
        enabled = enabled,
        interactionSource = interactionSource,
        modifier = modifier
            .fillMaxWidth()
            .height(dimensionResource(com.intuit.sdp.R.dimen._40sdp))
            .pressScale(interactionSource = interactionSource, enabled = enabled),
        shape = RoundedCornerShape(dimensionResource(com.intuit.sdp.R.dimen._10sdp)),
    ) {
        Text(text = text)
    }
}

@Composable
fun AppTextButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    debounceMs: Long = DEFAULT_CLICK_DEBOUNCE_MS,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val singleClick = rememberSingleClick(debounceMs = debounceMs, onClick = onClick)

    TextButton(
        onClick = singleClick,
        enabled = enabled,
        interactionSource = interactionSource,
        modifier = modifier.pressScale(
            interactionSource = interactionSource,
            enabled = enabled,
            pressedScale = 0.94f,
        ),
    ) {
        Text(text = text)
    }
}

@Composable
fun AppIconButton(
    icon: ImageVector,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    tint: Color = MaterialTheme.colorScheme.onSurface,
    debounceMs: Long = DEFAULT_CLICK_DEBOUNCE_MS,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val singleClick = rememberSingleClick(debounceMs = debounceMs, onClick = onClick)

    IconButton(
        onClick = singleClick,
        enabled = enabled,
        interactionSource = interactionSource,
        modifier = modifier.pressScale(
            interactionSource = interactionSource,
            enabled = enabled,
            pressedScale = 0.90f,
        ),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint,
        )
    }
}
