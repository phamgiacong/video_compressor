package com.cenzstudio.baseproject.ui.language

import androidx.compose.runtime.Immutable

@Immutable
data class LanguageUiState(
    val languages: List<Language> = SupportedLanguages.all,
    val selectedCode: String = "en",
    val selectedCountry: String = "US",
)
