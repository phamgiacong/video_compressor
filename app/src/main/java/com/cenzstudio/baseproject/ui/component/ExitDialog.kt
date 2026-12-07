package com.cenzstudio.baseproject.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import com.cenzstudio.baseproject.R

@Composable
fun ExitDialog(
    onDismiss: () -> Unit,
    onConfirmExit: () -> Unit,
) {
    ConfirmDialog(
        title = stringResource(R.string.exit_dialog_title),
        message = stringResource(R.string.exit_dialog_message),
        confirmText = stringResource(R.string.action_exit),
        dismissText = stringResource(R.string.action_cancel),
        onConfirm = onConfirmExit,
        onDismiss = onDismiss,
        icon = Icons.AutoMirrored.Filled.ExitToApp,
        iconTint = colorResource(R.color.status_warning),
    )
}
