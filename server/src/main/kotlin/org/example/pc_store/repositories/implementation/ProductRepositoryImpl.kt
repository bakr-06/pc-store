package org.example.pc_store.repositories.implementation

import io.ktor.server.auth.UserIdPrincipal
import org.example.pc_store.models.db.ProductItemTable
import org.example.pc_store.models.db.ProductTable
import org.example.pc_store.models.db.UserReviewTable
import org.example.pc_store.models.db.UserReviewTable.ratingValue
import org.example.pc_store.models.dto.ProductRequest
import org.example.pc_store.models.dto.ProductResponse
import org.example.pc_store.models.dto.ReviewRequest
import org.example.pc_store.models.dto.ReviewResponse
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
            JoinType.INNER,
            onColumn = ProductTable.id,
            otherColumn = ProductItemTable.productId
        )
            .selectAll()
            .map {
                ProductResponse(
                    id = it[ProductTable.id].value,
                    name = it[ProductTable.name],
                    description = it[ProductTable.description],
                    categoryId = it[ProductTable.categoryId].value,
                    price = it[ProductItemTable.price]
                )
            }


    override fun getProductsByCategoryId(categoryId: Int): List<ProductResponse> =
        ProductTable.join(
            ProductItemTable,
            JoinType.INNER,
            onColumn = ProductTable.id,
            otherColumn = ProductItemTable.productId
        )
            .selectAll()
            .where { ProductTable.categoryId eq categoryId }
            .map {
                ProductResponse(
                    id = it[ProductTable.id].value,
                    name = it[ProductTable.name],
                    description = it[ProductTable.description],
                    categoryId = it[ProductTable.categoryId].value,
                    price = it[ProductItemTable.price]
                )
            }


    override fun getProductById(id: Int): ProductResponse? =
        ProductTable.join(
            ProductItemTable,
            JoinType.INNER,
            onColumn = ProductTable.id,
            otherColumn = ProductItemTable.productId
        )
            .selectAll()
            .where { ProductTable.id eq id }
            .map {
                ProductResponse(
                    id = it[ProductTable.id].value,
                    name = it[ProductTable.name],
                    description = it[ProductTable.description],
                    categoryId = it[ProductTable.categoryId].value,
                    price = it[ProductItemTable.price]
                )
            }.firstOrNull()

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

    override fun updateProduct(id: Int, productRequest: ProductRequest) { /* TODO: Implement later */ }

    override fun deleteProduct(id: Int): Int = ProductTable.deleteWhere { ProductTable.id eq id }

    override fun getProductReviews(id: Int): List<ReviewResponse> =
        UserReviewTable
            .selectAll()
            .where { UserReviewTable.orderedProductId eq id }
            .map {
                ReviewResponse(
                    id = it[UserReviewTable.id].value,
                    userId = it[UserReviewTable.userId].value,
                    orderedProductId = it[UserReviewTable.orderedProductId].value,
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

    override fun deleteReview(id: Int): Int = UserReviewTable.deleteWhere { UserReviewTable.id eq id }
}