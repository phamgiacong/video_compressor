package com.cenzstudio.baseproject.core.datastore

import android.content.Context
import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.appSettingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "settings",
    corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
)

@Singleton
class AppSettingsDataStoreManager @Inject constructor(
    @param:ApplicationContext private val context: Context,
) {
    companion object {
        private val IS_INTRO_COMPLETED = booleanPreferencesKey("is_intro_completed")
        private val IS_LANGUAGE_COMPLETED = booleanPreferencesKey("is_language_completed")
        private val COUNTRY_LANGUAGE = stringPreferencesKey("country_language")
        private val KEY_LANGUAGE = stringPreferencesKey("key_language")
        private val THEME_MODE = stringPreferencesKey("theme_mode")

        private const val TAG = "AppSettingsDataStore"
    }

    private val prefs: Flow<Preferences> = context.appSettingsDataStore.data
        .catch { if (it is IOException) emit(emptyPreferences()) else throw it }

    private fun <T> value(read: (Preferences) -> T): Flow<T> = prefs.map(read).distinctUntilChanged()

    private suspend fun edit(block: (MutablePreferences) -> Unit) {
        try {
            context.appSettingsDataStore.edit { block(it) }
        } catch (e: IOException) {
            Log.w(TAG, "Unable to write settings", e)
        }
    }

    // Onboarding
    val isIntroCompleted: Flow<Boolean> = value { it[IS_INTRO_COMPLETED] ?: false }
    val isLanguageCompleted: Flow<Boolean> = value { it[IS_LANGUAGE_COMPLETED] ?: false }

    suspend fun saveIntroCompleted(completed: Boolean) = edit { it[IS_INTRO_COMPLETED] = completed }
    suspend fun saveLanguageCompleted(completed: Boolean) = edit { it[IS_LANGUAGE_COMPLETED] = completed }

    // Language
    suspend fun saveLanguage(key: String, country: String) {
        context.getSharedPreferences(LanguageCacheManager.PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putString(LanguageCacheManager.KEY_LANGUAGE, key)
            .putString(LanguageCacheManager.KEY_COUNTRY, country)
            .apply()

        edit {
            it[KEY_LANGUAGE] = key
            it[COUNTRY_LANGUAGE] = country
        }
    }

    // Theme: "system", "light", "dark"
    val themeMode: Flow<String> = value { it[THEME_MODE] ?: "system" }
    suspend fun saveThemeMode(mode: String) = edit { it[THEME_MODE] = mode }
}
