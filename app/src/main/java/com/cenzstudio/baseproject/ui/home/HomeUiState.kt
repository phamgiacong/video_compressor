package com.cenzstudio.baseproject.ui.home

import androidx.compose.runtime.Immutable

enum class HomeTab {
    DASHBOARD,
    SETTINGS,
}

@Immutable
data class HomeUiState(
    val selectedTab: HomeTab = HomeTab.DASHBOARD,
    val themeMode: String = "system",
)
