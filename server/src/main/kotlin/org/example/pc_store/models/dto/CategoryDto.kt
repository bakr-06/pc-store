package org.example.pc_store.models.dto

import kotlinx.serialization.Serializable

@Serializable
data class CategoryDto(
    val id: Int,
    val parentCategoryId: Int?,
    val categoryName: String,
)
