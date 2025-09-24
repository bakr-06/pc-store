package org.example.pc_store.models.dto

import kotlinx.serialization.Serializable
import org.example.pc_store.models.db.ProductItemTable
import org.example.pc_store.models.db.ProductTable
import org.jetbrains.exposed.sql.Query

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

fun Query.toProductResponse(): List<ProductResponse> {
    this.map {
        ProductResponse(
            id = it[ProductTable.id].value,
            categoryId = it[ProductTable.categoryId].value,
            name = it[ProductTable.name],
            description = it[ProductTable.description],
            price = it[ProductItemTable.price],
            stockStatus = it[ProductItemTable.quantity] > 0
        )
    }
}
