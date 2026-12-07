package com.cenzstudio.baseproject.ui.language

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cenzstudio.baseproject.core.datastore.AppSettingsDataStoreManager
import com.cenzstudio.baseproject.core.datastore.LanguageCacheManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LanguageViewModel @Inject constructor(
    private val dataStoreManager: AppSettingsDataStoreManager,
    languageCacheManager: LanguageCacheManager,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        LanguageUiState(
            selectedCode = languageCacheManager.getLanguageKeyOrDefault(),
            selectedCountry = languageCacheManager.getCountryOrDefault(),
        )
    )
    val uiState: StateFlow<LanguageUiState> = _uiState.asStateFlow()

    fun selectLanguage(language: Language) {
        _uiState.update {
            it.copy(
                selectedCode = language.code,
                selectedCountry = language.country,
            )
        }
    }

    fun saveAndContinue(onDone: (String, String) -> Unit) {
        val state = _uiState.value
        viewModelScope.launch {
            dataStoreManager.saveLanguage(state.selectedCode, state.selectedCountry)
            dataStoreManager.saveLanguageCompleted(true)
            onDone(state.selectedCode, state.selectedCountry)
        }
    }
}
