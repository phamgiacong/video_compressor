package com.cenzstudio.baseproject.data

import com.cenzstudio.baseproject.core.datastore.AppSettingsDataStoreManager
import com.cenzstudio.baseproject.data.local.SampleDao
import com.cenzstudio.baseproject.data.local.toDomain
import com.cenzstudio.baseproject.data.local.toEntity
import com.cenzstudio.baseproject.domain.model.SampleItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SampleRepository @Inject constructor(
    private val dataStoreManager: AppSettingsDataStoreManager,
    private val sampleDao: SampleDao,
) {
    val themeMode: Flow<String> = dataStoreManager.themeMode

    suspend fun setThemeMode(mode: String) {
        dataStoreManager.saveThemeMode(mode)
    }

    fun observeItems(): Flow<List<SampleItem>> =
        sampleDao.observeAll().map { entities -> entities.map { it.toDomain() } }

    suspend fun upsertItem(item: SampleItem) {
        sampleDao.upsert(item.toEntity())
    }

    suspend fun deleteItem(id: String) {
        sampleDao.deleteById(id)
    }
}
