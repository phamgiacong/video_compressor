package com.cenzstudio.baseproject

import com.cenzstudio.baseproject.navigation.Routes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OnboardingStateTest {

    @Test
    fun `isReady is false when flags are null`() {
        assertFalse(MainUiState().isReady())
        assertFalse(MainUiState(isLanguageCompleted = true).isReady())
        assertFalse(MainUiState(isIntroCompleted = true).isReady())
    }

    @Test
    fun `isReady is true when both onboarding flags are loaded`() {
        assertTrue(MainUiState(isLanguageCompleted = false, isIntroCompleted = false).isReady())
    }

    @Test
    fun `getNextScreen routes through Language then Intro then Home`() {
        assertEquals(
            Routes.Language,
            MainUiState(isLanguageCompleted = false, isIntroCompleted = false).getNextScreen()
        )
        assertEquals(
            Routes.Intro,
            MainUiState(isLanguageCompleted = true, isIntroCompleted = false).getNextScreen()
        )
        assertEquals(
            Routes.Home,
            MainUiState(isLanguageCompleted = true, isIntroCompleted = true).getNextScreen()
        )
    }
}
