package org.example.pc_store.models.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductResponse(
    val id: Int,
    val categoryId: Int,
    val name: String,
    val description: String,
    val price: Float,
    val stockStatus: Boolean
)

@Serializable
data class ProductDetailsResponse(
    val id: Int,
    val categoryId: Int,
    val name: String,
    val description: String,
    val price: Float,
    val quantity: Int,
    val sku: String,
    val variations: List<VariationDto>
)

@Serializable
data class ProductRequest(
    val name: String,
    val description: String,
    val price: Float,
    val categoryId: Int,
    val quantity: Int,
    val sku: String
)

@Serializable
data class ProductItemDto(
    val id: Int,
    val productId: Int,
    val sku: String,
    val price: Double,
    val qty: Int
)

@Serializable
data class VariationDto(
    val key: String,
    val value: List<String>
)
