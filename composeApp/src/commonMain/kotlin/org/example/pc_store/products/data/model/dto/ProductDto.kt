package org.example.pc_store.products.data.model.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    val id: Int,
    val name: String,
    val categoryId: Int,
    val description: String,
    val price: Float,
    val stockStatus: Boolean
)
