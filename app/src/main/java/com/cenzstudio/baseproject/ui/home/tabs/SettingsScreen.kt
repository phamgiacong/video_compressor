package com.cenzstudio.baseproject.ui.home.tabs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.cenzstudio.baseproject.BuildConfig
import com.cenzstudio.baseproject.R
import com.cenzstudio.baseproject.ui.component.ListRow

@Composable
fun SettingsTab(
    themeMode: String,
    onCycleTheme: () -> Unit,
    onOpenLanguage: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(dimensionResource(com.intuit.sdp.R.dimen._16sdp)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(com.intuit.sdp.R.dimen._12sdp))
    ) {
        ListRow(
            title = stringResource(R.string.settings_theme),
            trailingText = themeMode,
            onClick = onCycleTheme,
        )

        ListRow(
            title = stringResource(R.string.settings_language),
            onClick = onOpenLanguage,
            trailingContent = {
                Text(
                    text = stringResource(R.string.action_change),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
            },
        )

        ListRow(
            title = stringResource(R.string.settings_version),
            trailingText = BuildConfig.VERSION_NAME,
        )
    }
}
