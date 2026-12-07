package com.cenzstudio.baseproject.core.datastore

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Synchronous language cache backed by SharedPreferences for attachBaseContext()
 * before a Coroutine scope is available.
 */
@Singleton
class LanguageCacheManager @Inject constructor(
    @param:ApplicationContext private val context: Context
) {
    companion object {
        const val PREFS_NAME = "language_cache"
        const val KEY_LANGUAGE = "key_language"
        const val KEY_COUNTRY = "country_language"
        private const val DEFAULT_LANGUAGE = "en"
        private const val DEFAULT_COUNTRY = "US"
    }

    private val prefs by lazy {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun getSavedLanguageKey(): String? = prefs.getString(KEY_LANGUAGE, null)

    fun getLanguageKeyOrDefault(): String =
        prefs.getString(KEY_LANGUAGE, DEFAULT_LANGUAGE) ?: DEFAULT_LANGUAGE

    fun getCountryOrDefault(): String =
        prefs.getString(KEY_COUNTRY, DEFAULT_COUNTRY) ?: DEFAULT_COUNTRY

    fun getLanguageAndCountry(): Pair<String, String> =
        getLanguageKeyOrDefault() to getCountryOrDefault()
}
