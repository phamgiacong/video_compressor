package com.cenzstudio.baseproject.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.cenzstudio.baseproject.domain.model.SampleItem

@Entity(tableName = "sample_items")
data class SampleEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val subtitle: String = "",
    val createdAt: Long = System.currentTimeMillis(),
)

fun SampleEntity.toDomain(): SampleItem = SampleItem(
    id = id,
    title = title,
    subtitle = subtitle,
)

fun SampleItem.toEntity(): SampleEntity = SampleEntity(
    id = id,
    title = title,
    subtitle = subtitle,
)
