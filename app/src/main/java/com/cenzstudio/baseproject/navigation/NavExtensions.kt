package com.cenzstudio.baseproject.navigation

import android.util.Log
import androidx.navigation.NavController
import androidx.navigation.NavOptionsBuilder

/** Navigates to a type-safe [route]; a failure (unknown / duplicate destination) is logged, not thrown. */
fun <T : Any> NavController.safeNavigate(
    route: T,
    builder: NavOptionsBuilder.() -> Unit = {}
) {
    runCatching {
        this.navigate(route, builder)
    }.onFailure { e ->
        Log.e("NavExt", "safeNavigate failed for route=$route", e)
    }
}

/** Pops the back stack only if there is a previous destination. */
fun NavController.safePopBackStack() {
    if (this.previousBackStackEntry != null) {
        runCatching {
            this.popBackStack()
        }
    }
}
