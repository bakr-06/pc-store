package org.example.pc_store.repositories.implementation

import org.example.pc_store.models.db.ProductConfigurationTable
import org.example.pc_store.models.db.ProductItemTable
import org.example.pc_store.models.db.ProductTable
import org.example.pc_store.models.db.UserReviewTable
import org.example.pc_store.models.db.UserReviewTable.orderedProductId
import org.example.pc_store.models.db.UserReviewTable.ratingValue
import org.example.pc_store.models.db.VariationOptionTable
import org.example.pc_store.models.db.VariationTable
import org.example.pc_store.models.dto.ProductDetailsResponse
import org.example.pc_store.models.dto.ProductRequest
import org.example.pc_store.models.dto.ProductResponse
import org.example.pc_store.models.dto.ReviewRequest
import org.example.pc_store.models.dto.ReviewResponse
import org.example.pc_store.models.dto.VariationDto
import org.example.pc_store.models.dto.toProductResponse
import org.example.pc_store.repositories.ProductRepository
import org.jetbrains.exposed.sql.JoinType
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import java.math.BigDecimal

class ProductRepositoryImpl : ProductRepository {
    override fun getAllProducts(): List<ProductResponse> =
        ProductTable.join(
            ProductItemTable,
            JoinType.LEFT,
            onColumn = ProductTable.id,
            otherColumn = ProductItemTable.productId
        )
            .selectAll()
            .toProductResponse()

    override fun getProductsByCategoryId(categoryId: Int): List<ProductResponse> =
        ProductTable.join(
            ProductItemTable,
            JoinType.LEFT,
            onColumn = ProductTable.id,
            otherColumn = ProductItemTable.productId
        )
            .selectAll()
            .where { ProductTable.categoryId eq categoryId }
            .toProductResponse()


    override fun getProductById(id: Int): ProductResponse =
        ProductTable.join(
            ProductItemTable,
            JoinType.LEFT,
            onColumn = ProductTable.id,
            otherColumn = ProductItemTable.productId
        )
            .selectAll()
            .where { ProductTable.id eq id }
            .toProductResponse()
            .first()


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

    fun getProductVariation(productItemId: Int): List<VariationDto> =
        ProductConfigurationTable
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


    override fun createProduct(productRequest: ProductRequest) {
        val id = ProductTable.insert {
            it[name] = productRequest.name
            it[description] = productRequest.description
            it[categoryId] = productRequest.categoryId
        } get ProductTable.id

        ProductItemTable.insert {
            it[productId] = id
            it[sku] = productRequest.sku
            it[quantity] = productRequest.quantity
            it[price] = productRequest.price
        }
    }

    override fun updateProduct(id: Int, productRequest: ProductRequest) {
        TODO("Not yet implemented")
    }

    override fun deleteProduct(id: Int) = ProductTable.deleteWhere { ProductTable.id eq id }

    override fun getProductReviews(id: Int): List<ReviewResponse> =
        UserReviewTable
            .selectAll()
            .where { orderedProductId eq id }
            .map {
                ReviewResponse(
                    id = it[UserReviewTable.id].value,
                    userId = it[UserReviewTable.userId].value,
                    orderedProductId = it[orderedProductId].value,
                    ratingValue = it[ratingValue].toDouble(),
                )
            }

    override fun createReview(reviewRequest: ReviewRequest, userId: Int) {
        UserReviewTable.insert {
            it[this.userId] = userId
            it[orderedProductId] = reviewRequest.orderedProductId
            it[ratingValue] = BigDecimal(reviewRequest.ratingValue)
        }
    }

    override fun deleteReview(id: Int) = UserReviewTable.deleteWhere { UserReviewTable.id eq id }
}