package org.example.pc_store.repositories.implementation

import org.example.pc_store.models.db.ProductConfigurationTable
import org.example.pc_store.models.db.ProductItemTable
import org.example.pc_store.models.db.ProductTable
import org.example.pc_store.models.db.VariationOptionTable
import org.example.pc_store.models.db.VariationTable
import org.example.pc_store.models.dto.ProductDetailsResponse
import org.example.pc_store.models.dto.ProductRequest
import org.example.pc_store.models.dto.ProductResponse
import org.example.pc_store.models.dto.ReviewRequest
import org.example.pc_store.models.dto.ReviewResponse
import org.example.pc_store.models.dto.VariationDto
import org.example.pc_store.repositories.ProductRepository
import org.jetbrains.exposed.sql.JoinType
import org.jetbrains.exposed.sql.selectAll

class ProductRepositoryImpl : ProductRepository {
    override fun getAllProducts(): List<ProductResponse> =
        ProductTable.join(
            ProductItemTable,
            JoinType.LEFT,
            onColumn = ProductTable.id,
            otherColumn = ProductItemTable.productId
        )
            .selectAll()
            .map {
                ProductResponse(
                    id = it[ProductTable.id].value,
                    categoryId = it[ProductTable.categoryId].value,
                    name = it[ProductTable.name],
                    description = it[ProductTable.description],
                    price = it[ProductItemTable.price],
                    stockStatus = it[ProductItemTable.quantity] > 0
                )
            }


    override fun getProductsByCategoryId(categoryId: Int): List<ProductResponse> {
        TODO("Not yet implemented")
    }

    override fun getProductById(id: Int): ProductResponse {
        TODO("Not yet implemented")
    }

    override fun getProductDetailsById(id: Int): ProductDetailsResponse =
        ProductTable.join(
            ProductItemTable,
            JoinType.LEFT,
            onColumn = ProductTable.id,
            otherColumn = ProductItemTable.productId
        ).join(
            ProductConfigurationTable,
            JoinType.LEFT,
            onColumn = ProductItemTable.id,
            otherColumn = ProductConfigurationTable.productItemId
        ).join(
            VariationOptionTable,
            JoinType.LEFT,
            onColumn = ProductConfigurationTable.variationOptionId,
            otherColumn = VariationOptionTable.id
        ).join(
            VariationTable,
            JoinType.LEFT,
            onColumn = VariationOptionTable.variationId,
            otherColumn = VariationTable.id
        )
            .selectAll()
            .where { ProductTable.id eq id }
            .map {
                ProductDetailsResponse(
                    id = it[ProductTable.id].value,
                    categoryId = it[ProductTable.categoryId].value,
                    name = it[ProductTable.name],
                    description = it[ProductTable.description],
                    price = it[ProductItemTable.price],
                    quantity = it[ProductItemTable.quantity],
                    sku = it[ProductItemTable.sku],
                    variations = getProductVariation(it[ProductItemTable.id].value)
                )
            }.first()

    fun getProductVariation(productItemId: Int): List<VariationDto> {
        return ProductConfigurationTable
            .join(
                VariationOptionTable,
                JoinType.LEFT,
                onColumn = ProductConfigurationTable.variationOptionId,
                otherColumn = VariationOptionTable.id
            ).join(
                VariationTable,
                JoinType.LEFT,
                onColumn = VariationOptionTable.variationId,
                otherColumn = VariationTable.id
            )
            .select(
                VariationTable.value,
                ProductConfigurationTable.variationOptionId,
                VariationOptionTable.value
            )
            .where { ProductConfigurationTable.productItemId eq productItemId }
            .groupBy { it[VariationTable.value] }
            .map {
                VariationDto(
                    key = it.key,
                    value = it.value.map { it[VariationOptionTable.value] }
                )
            }
    }


    override fun createProduct(productRequest: ProductRequest) {
        TODO("Not yet implemented")
    }

    override fun updateProduct(id: Int, productRequest: ProductRequest) {
        TODO("Not yet implemented")
    }

    override fun deleteProduct(id: Int): Int {
        TODO("Not yet implemented")
    }

    override fun getProductReviews(id: Int): List<ReviewResponse> {
        TODO("Not yet implemented")
    }

    override fun createReview(reviewRequest: ReviewRequest, userId: Int) {
        TODO("Not yet implemented")
    }

    override fun deleteReview(id: Int): Int {
        TODO("Not yet implemented")
    }
}