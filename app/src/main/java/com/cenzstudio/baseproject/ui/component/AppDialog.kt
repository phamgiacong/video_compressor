package com.cenzstudio.baseproject.ui.component

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.cenzstudio.baseproject.R

enum class PopupStatus {
    SUCCESS,
    WARNING,
    ERROR,
    INFO,
}

/**
 * Base polished popup container with spring entrance animation, optional top icon badge,
 * title, subtitle, and custom content slot.
 */
@Composable
fun AppDialog(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    message: String? = null,
    icon: ImageVector? = null,
    iconTint: Color = MaterialTheme.colorScheme.primary,
    dismissOnBackPress: Boolean = true,
    dismissOnClickOutside: Boolean = true,
    content: @Composable ColumnScope.() -> Unit = {},
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.90f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow,
        ),
        label = "dialogScale",
    )
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessMedium),
        label = "dialogAlpha",
    )

    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            dismissOnBackPress = dismissOnBackPress,
            dismissOnClickOutside = dismissOnClickOutside,
        ),
    ) {
        Surface(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = dimensionResource(com.intuit.sdp.R.dimen._20sdp))
                .widthIn(max = dimensionResource(com.intuit.sdp.R.dimen._320sdp))
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    this.alpha = alpha
                },
            shape = RoundedCornerShape(dimensionResource(com.intuit.sdp.R.dimen._18sdp)),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = dimensionResource(com.intuit.sdp.R.dimen._6sdp),
            shadowElevation = dimensionResource(com.intuit.sdp.R.dimen._10sdp),
            border = BorderStroke(
                width = dimensionResource(com.intuit.sdp.R.dimen._1sdp),
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.6f),
            ),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(dimensionResource(com.intuit.sdp.R.dimen._20sdp)),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                if (icon != null) {
                    Box(
                        modifier = Modifier
                            .size(dimensionResource(com.intuit.sdp.R.dimen._46sdp))
                            .clip(CircleShape)
                            .background(iconTint.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = iconTint,
                            modifier = Modifier.size(dimensionResource(com.intuit.sdp.R.dimen._24sdp)),
                        )
                    }
                    Spacer(modifier = Modifier.height(dimensionResource(com.intuit.sdp.R.dimen._14sdp)))
                }

                if (!title.isNullOrBlank()) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                    )
                }

                if (!message.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(dimensionResource(com.intuit.sdp.R.dimen._6sdp)))
                    Text(
                        text = message,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                }

                content()
            }
        }
    }
}

/**
 * Status popup (Success / Warning / Error / Info) with semantic icon badge and single action button.
 */
@Composable
fun AppStatusDialog(
    status: PopupStatus,
    title: String,
    message: String,
    onDismiss: () -> Unit,
    confirmText: String = stringResource(R.string.action_ok),
    onConfirm: () -> Unit = onDismiss,
) {
    val (icon, tint) = when (status) {
        PopupStatus.SUCCESS -> Icons.Default.CheckCircle to colorResource(R.color.status_success)
        PopupStatus.WARNING -> Icons.Default.Warning to colorResource(R.color.status_warning)
        PopupStatus.ERROR -> Icons.Default.Error to colorResource(R.color.status_error)
        PopupStatus.INFO -> Icons.Default.Info to colorResource(R.color.status_info)
    }

    AppDialog(
        onDismissRequest = onDismiss,
        title = title,
        message = message,
        icon = icon,
        iconTint = tint,
    ) {
        Spacer(modifier = Modifier.height(dimensionResource(com.intuit.sdp.R.dimen._18sdp)))
        AppPrimaryButton(
            text = confirmText,
            onClick = onConfirm,
        )
    }
}

/**
 * Input popup with OutlinedTextField, optional placeholder, and Confirm / Cancel buttons.
 */
@Composable
fun AppInputDialog(
    title: String,
    initialValue: String = "",
    placeholder: String = "",
    message: String? = null,
    confirmText: String = stringResource(R.string.action_continue),
    dismissText: String = stringResource(R.string.action_cancel),
    onConfirm: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    var text by remember(initialValue) { mutableStateOf(initialValue) }

    AppDialog(
        onDismissRequest = onDismiss,
        title = title,
        message = message,
    ) {
        Spacer(modifier = Modifier.height(dimensionResource(com.intuit.sdp.R.dimen._14sdp)))
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            singleLine = true,
            placeholder = if (placeholder.isNotBlank()) {
                { Text(text = placeholder) }
            } else null,
            shape = RoundedCornerShape(dimensionResource(com.intuit.sdp.R.dimen._10sdp)),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(modifier = Modifier.height(dimensionResource(com.intuit.sdp.R.dimen._16sdp)))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(dimensionResource(com.intuit.sdp.R.dimen._10sdp)),
        ) {
            AppSecondaryButton(
                text = dismissText,
                onClick = onDismiss,
                modifier = Modifier.weight(1f),
            )
            AppPrimaryButton(
                text = confirmText,
                enabled = text.isNotBlank(),
                onClick = { onConfirm(text.trim()) },
                modifier = Modifier.weight(1f),
            )
        }
    }
}

/**
 * Non-dismissible (by default) loading popup.
 */
@Composable
fun AppLoadingDialog(
    message: String = stringResource(R.string.dialog_loading_default),
    dismissOnBackPress: Boolean = false,
    dismissOnClickOutside: Boolean = false,
    onDismissRequest: () -> Unit = {},
) {
    AppDialog(
        onDismissRequest = onDismissRequest,
        dismissOnBackPress = dismissOnBackPress,
        dismissOnClickOutside = dismissOnClickOutside,
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(dimensionResource(com.intuit.sdp.R.dimen._36sdp)),
        )
        Spacer(modifier = Modifier.height(dimensionResource(com.intuit.sdp.R.dimen._14sdp)))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}
