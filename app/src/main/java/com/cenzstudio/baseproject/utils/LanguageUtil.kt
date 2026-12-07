package com.cenzstudio.baseproject.utils

import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import java.util.Locale

fun Context.updateBaseContextLocale(language: String, country: String): Context {
    val locale = if (country.isNotBlank()) Locale.Builder().setLanguage(language).setRegion(country).build()
    else Locale.Builder().setLanguage(language).build()
    Locale.setDefault(locale)
    val config = Configuration(resources.configuration)
    config.setLocale(locale)
    config.setLayoutDirection(locale)
    return createConfigurationContext(config)
}

fun Context.localizedResources(language: String, country: String): Resources {
    return updateBaseContextLocale(language, country).resources
}
