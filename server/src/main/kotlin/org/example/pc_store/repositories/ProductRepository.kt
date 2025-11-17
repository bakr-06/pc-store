package org.example.pc_store.repositories

import org.example.pc_store.models.dto.ProductDetailsResponse
import org.example.pc_store.models.dto.ProductRequest
import org.example.pc_store.models.dto.ProductResponse
import org.example.pc_store.models.dto.ReviewRequest
import org.example.pc_store.models.dto.ReviewResponse

interface ProductRepository {

    fun getAllProducts(): List<ProductResponse>

    fun getProductsByCategoryId(categoryId: Int): List<ProductResponse>

    fun getProductById(id: Int): ProductResponse

    fun getProductDetailsById(id: Int): ProductDetailsResponse

    fun createProduct(productRequest: ProductRequest)

    fun updateProduct(id: Int, productRequest: ProductRequest)

    fun deleteProduct(id: Int): Int

    fun getProductReviews(id: Int): List<ReviewResponse>

    fun createReview(reviewRequest: ReviewRequest, userId: Int)

    fun deleteReview(id: Int): Int

}