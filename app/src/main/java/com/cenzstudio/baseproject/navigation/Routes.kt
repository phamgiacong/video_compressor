package com.cenzstudio.baseproject.navigation

import kotlinx.serialization.Serializable

/**
 * Every destination of the app. Route args are plain strings/longs (type-safe navigation encodes them);
 * every field of a `data class` route has a default value.
 */
@Serializable
sealed interface Routes {
    @Serializable data object Splash : Routes
    @Serializable data object Language : Routes
    @Serializable data object Intro : Routes
    @Serializable data object Home : Routes
}
