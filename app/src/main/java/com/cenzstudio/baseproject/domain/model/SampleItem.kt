package com.cenzstudio.baseproject.domain.model

import androidx.compose.runtime.Immutable

@Immutable
data class SampleItem(
    val id: String,
    val title: String,
    val subtitle: String = ""
)
