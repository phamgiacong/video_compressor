package com.cenzstudio.baseproject.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cenzstudio.baseproject.data.SampleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: SampleRepository,
) : ViewModel() {

    private val selectedTab = MutableStateFlow(HomeTab.DASHBOARD)

    val uiState: StateFlow<HomeUiState> = combine(
        selectedTab,
        repository.themeMode,
    ) { tab, theme ->
        HomeUiState(
            selectedTab = tab,
            themeMode = theme,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = HomeUiState(),
    )

    fun selectTab(tab: HomeTab) {
        selectedTab.value = tab
    }

    fun cycleTheme() {
        viewModelScope.launch {
            val next = when (uiState.value.themeMode) {
                "system" -> "light"
                "light" -> "dark"
                else -> "system"
            }
            repository.setThemeMode(next)
        }
    }
}
