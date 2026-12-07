package com.cenzstudio.baseproject.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface SampleDao {

    @Query("SELECT * FROM sample_items ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<SampleEntity>>

    @Query("SELECT * FROM sample_items WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): SampleEntity?

    @Upsert
    suspend fun upsert(entity: SampleEntity)

    @Query("DELETE FROM sample_items WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM sample_items")
    suspend fun clearAll()
}
