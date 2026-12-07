package com.cenzstudio.baseproject.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import com.cenzstudio.baseproject.R

@Composable
fun BaseProjectTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = colorResource(id = R.color.brand_primary_dark),
            onPrimary = colorResource(id = R.color.black),
            background = colorResource(id = R.color.surface_background_dark),
            onBackground = colorResource(id = R.color.text_primary_dark),
            surface = colorResource(id = R.color.surface_card_dark),
            onSurface = colorResource(id = R.color.text_primary_dark),
            surfaceVariant = colorResource(id = R.color.surface_variant_dark),
            onSurfaceVariant = colorResource(id = R.color.text_secondary_dark),
            outline = colorResource(id = R.color.border_subtle_dark),
        )
    } else {
        lightColorScheme(
            primary = colorResource(id = R.color.brand_primary),
            onPrimary = colorResource(id = R.color.white),
            background = colorResource(id = R.color.surface_background),
            onBackground = colorResource(id = R.color.text_primary),
            surface = colorResource(id = R.color.surface_card),
            onSurface = colorResource(id = R.color.text_primary),
            surfaceVariant = colorResource(id = R.color.surface_variant),
            onSurfaceVariant = colorResource(id = R.color.text_secondary),
            outline = colorResource(id = R.color.border_subtle),
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        content = content,
    )
}
