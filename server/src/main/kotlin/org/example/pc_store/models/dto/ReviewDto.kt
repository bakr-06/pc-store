package org.example.pc_store.models.dto

import kotlinx.serialization.Serializable

@Serializable
data class ReviewDto(
    val id: Int,
    val userId: Int,
    val orderedProductId: Int,
    val ratingValue: Double,
)