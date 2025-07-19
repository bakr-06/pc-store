package org.example.pc_store.models.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductResponse(
    val id: Int,
    val name: String,
    val description: String,
    val price: Float,
    val categoryId: Int,
    val variants: List<VariantDto> = emptyList(),
    val isInStock: Boolean = true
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
data class VariantDto(
    val id: Int,               // ProductItemTable.id
    val sku: String,           // ProductItemTable.sku
    val availableQuantity: Int, // ProductItemTable.quantity
    val options: Map<String, String> // e.g., "Color" to "Red" (from VariationOptionTable)
)
