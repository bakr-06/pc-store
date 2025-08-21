package org.example.pc_store.services

import org.example.pc_store.models.dto.ProductRequest
import org.example.pc_store.models.dto.ProductResponse
import org.example.pc_store.models.dto.ReviewDto
import org.example.pc_store.repositories.ProductRepository
import org.jetbrains.exposed.sql.transactions.transaction

class ProductService(private val repository: ProductRepository) {
    fun getAllProducts(): List<ProductResponse> =
        transaction { repository.getAllProducts() }

    fun getProductsByCategoryId(categoryId: Int): List<ProductResponse> =
        transaction { repository.getProductsByCategoryId(categoryId) }

    fun getProductById(id: Int): ProductResponse? =
        transaction { repository.getProductById(id) }

    fun createProduct(productRequest: ProductRequest) =
        transaction { repository.createProduct(productRequest) }

    // Repository function not implemented yet
    fun updateProduct(productId: Int, productRequest: ProductRequest) =
        transaction { repository.updateProduct(productId, productRequest) }

    fun deleteProduct(id: Int): Int = transaction { repository.deleteProduct(id) }

    fun getProductReviews(productId: Int): List<ReviewDto> =
        transaction { repository.getProductReviews(productId) }

    fun addReview(reviewDto: ReviewDto) =
        transaction { repository.createReview(reviewDto) }

    fun deleteReview(id: Int) = transaction { repository.deleteReview(id) }
}