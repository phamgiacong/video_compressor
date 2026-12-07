package com.cenzstudio.baseproject

import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.os.Bundle
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.addCallback
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cenzstudio.baseproject.core.datastore.LanguageCacheManager
import com.cenzstudio.baseproject.navigation.AppNavGraph
import com.cenzstudio.baseproject.navigation.Routes
import com.cenzstudio.baseproject.ui.component.ExitDialog
import com.cenzstudio.baseproject.ui.theme.BaseProjectTheme
import com.cenzstudio.baseproject.utils.localizedResources
import com.cenzstudio.baseproject.utils.updateBaseContextLocale
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val mainViewModel: MainViewModel by viewModels()
    private var currentRoute: String = ""
    private var showExitDialog by mutableStateOf(false)

    private var runtimeLanguage: Pair<String, String>? = null
    private var languageResources: Resources? = null
    private var languageVersion by mutableIntStateOf(0)

    override fun attachBaseContext(newBase: Context) {
        val cache = LanguageCacheManager(newBase)
        val (lang, country) = cache.getLanguageAndCountry()
        super.attachBaseContext(newBase.updateBaseContextLocale(lang, country))
    }

    override fun getResources(): Resources {
        return languageResources ?: super.getResources()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = true

        val uiState = mainViewModel.uiState
        splashScreen.setKeepOnScreenCondition {
            !uiState.value.isReady()
        }

        onBackPressedDispatcher.addCallback(this) {
            if (currentRoute == Routes.Home::class.qualifiedName) {
                showExitDialog = true
            } else {
                isEnabled = false
                onBackPressedDispatcher.onBackPressed()
                isEnabled = true
            }
        }

        setContent {
            val mainUiState by mainViewModel.uiState.collectAsStateWithLifecycle()

            val platformConfiguration = LocalConfiguration.current
            val platformLayoutDirection = LocalLayoutDirection.current
            val configuration = remember(platformConfiguration, languageVersion) {
                if (languageVersion == 0) platformConfiguration
                else Configuration(platformConfiguration).apply { setLocale(resources.configuration.locales[0]) }
            }
            val layoutDirection = if (languageVersion == 0) platformLayoutDirection
            else if (configuration.layoutDirection == View.LAYOUT_DIRECTION_RTL) LayoutDirection.Rtl
            else LayoutDirection.Ltr

            val darkTheme = when (mainUiState.themeMode) {
                "dark" -> true
                "light" -> false
                else -> isSystemInDarkTheme()
            }

            SideEffect {
                WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = !darkTheme
            }

            CompositionLocalProvider(
                LocalConfiguration provides configuration,
                LocalLayoutDirection provides layoutDirection,
            ) {
                BaseProjectTheme(darkTheme = darkTheme) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        if (mainUiState.isReady()) {
                            AppNavGraph(
                                startDestination = Routes.Splash,
                                onRouteChanged = { currentRoute = it },
                                onLanguageSelected = { key, country -> applySavedLanguage(key, country) },
                                onCompleteIntro = { mainViewModel.completeIntro() },
                                getNextScreen = { mainViewModel.getNextScreen() },
                            )
                        }

                        if (showExitDialog) {
                            ExitDialog(
                                onDismiss = { showExitDialog = false },
                                onConfirmExit = {
                                    showExitDialog = false
                                    finish()
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    private fun applySavedLanguage(key: String, country: String) {
        runtimeLanguage = key to country
        languageResources = localizedResources(key, country)
        languageVersion++
    }
}
