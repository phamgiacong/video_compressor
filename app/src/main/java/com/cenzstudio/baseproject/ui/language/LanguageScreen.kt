package com.cenzstudio.baseproject.ui.language

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cenzstudio.baseproject.R
import com.cenzstudio.baseproject.ui.component.AppPrimaryButton
import com.cenzstudio.baseproject.ui.component.AppTopBar
import com.cenzstudio.baseproject.ui.component.singleClickable

@Composable
fun LanguageScreen(
    showBackButton: Boolean,
    onLanguageConfirmed: (String, String) -> Unit,
    onBack: () -> Unit,
    viewModel: LanguageViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .systemBarsPadding()
    ) {
        AppTopBar(
            title = stringResource(R.string.language_title),
            onNavigationClick = if (showBackButton) onBack else null,
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(dimensionResource(com.intuit.sdp.R.dimen._16sdp))
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(com.intuit.sdp.R.dimen._8sdp))
            ) {
                items(uiState.languages, key = { it.code }) { language ->
                    val isSelected = language.code == uiState.selectedCode
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .singleClickable(pressedScale = 0.98f) {
                                viewModel.selectLanguage(language)
                            },
                        shape = RoundedCornerShape(dimensionResource(com.intuit.sdp.R.dimen._10sdp)),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        border = BorderStroke(
                            width = dimensionResource(com.intuit.sdp.R.dimen._1sdp),
                            color = if (isSelected) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outline
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(dimensionResource(com.intuit.sdp.R.dimen._14sdp)),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = language.displayName,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (isSelected) {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(dimensionResource(com.intuit.sdp.R.dimen._12sdp)))

            AppPrimaryButton(
                text = stringResource(R.string.action_continue),
                onClick = { viewModel.saveAndContinue(onLanguageConfirmed) }
            )
        }
    }
}
