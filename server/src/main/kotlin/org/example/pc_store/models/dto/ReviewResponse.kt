package org.example.pc_store.models.dto

import kotlinx.serialization.Serializable


@Serializable
data class ReviewResponse(
    val id: Int,
    val userId: Int,
    val orderedProductId: Int,
    val ratingValue: Double,
)
@Serializable
data class ReviewRequest(
    val orderedProductId: Int,
    val ratingValue: Double,
)