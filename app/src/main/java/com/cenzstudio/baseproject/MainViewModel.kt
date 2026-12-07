package com.cenzstudio.baseproject

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cenzstudio.baseproject.core.datastore.AppSettingsDataStoreManager
import com.cenzstudio.baseproject.navigation.Routes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MainUiState(
    val isLanguageCompleted: Boolean? = null,
    val isIntroCompleted: Boolean? = null,
    val themeMode: String = "system",
) {
    fun getNextScreen(): Routes = when {
        isLanguageCompleted != true -> Routes.Language
        isIntroCompleted != true -> Routes.Intro
        else -> Routes.Home
    }

    fun isReady(): Boolean =
        isLanguageCompleted != null && isIntroCompleted != null
}

@HiltViewModel
class MainViewModel @Inject constructor(
    private val dataStoreManager: AppSettingsDataStoreManager,
) : ViewModel() {

    val uiState: StateFlow<MainUiState> = combine(
        dataStoreManager.isLanguageCompleted,
        dataStoreManager.isIntroCompleted,
        dataStoreManager.themeMode,
    ) { language, intro, themeMode ->
        MainUiState(
            isLanguageCompleted = language,
            isIntroCompleted = intro,
            themeMode = themeMode,
        )
    }.stateIn(viewModelScope, SharingStarted.Eagerly, MainUiState())

    fun getNextScreen(): Routes = uiState.value.getNextScreen()

    fun completeIntro() {
        viewModelScope.launch {
            dataStoreManager.saveIntroCompleted(true)
        }
    }
}
