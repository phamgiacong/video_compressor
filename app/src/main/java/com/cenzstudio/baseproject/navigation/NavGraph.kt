package com.cenzstudio.baseproject.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cenzstudio.baseproject.ui.home.HomeScreen
import com.cenzstudio.baseproject.ui.intro.IntroScreen
import com.cenzstudio.baseproject.ui.language.LanguageScreen
import com.cenzstudio.baseproject.ui.splash.SplashScreen

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController(),
    startDestination: Routes = Routes.Splash,
    onRouteChanged: (String) -> Unit = {},
    onLanguageSelected: (String, String) -> Unit = { _, _ -> },
    onCompleteIntro: () -> Unit = {},
    getNextScreen: () -> Routes = { Routes.Home },
) {
    LaunchedEffect(navController) {
        navController.currentBackStackEntryFlow.collect { entry ->
            onRouteChanged(entry.destination.route.orEmpty())
        }
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<Routes.Splash> {
            SplashScreen(
                onFinished = {
                    val next = getNextScreen()
                    navController.safeNavigate(next) {
                        popUpTo(Routes.Splash) { inclusive = true }
                    }
                }
            )
        }

        composable<Routes.Language> {
            val canGoBack = navController.previousBackStackEntry != null
            LanguageScreen(
                showBackButton = canGoBack,
                onLanguageConfirmed = { key, country ->
                    onLanguageSelected(key, country)
                    if (canGoBack) {
                        navController.safePopBackStack()
                    } else {
                        navController.safeNavigate(Routes.Intro) {
                            popUpTo(Routes.Language) { inclusive = true }
                        }
                    }
                },
                onBack = { navController.safePopBackStack() }
            )
        }

        composable<Routes.Intro> {
            IntroScreen(
                onFinished = {
                    onCompleteIntro()
                    navController.safeNavigate(Routes.Home) {
                        popUpTo(Routes.Intro) { inclusive = true }
                    }
                }
            )
        }

        composable<Routes.Home> {
            HomeScreen(
                onOpenLanguage = {
                    navController.safeNavigate(Routes.Language)
                }
            )
        }
    }
}
