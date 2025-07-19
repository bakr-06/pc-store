package org.example.pc_store.repositories

import org.example.pc_store.models.dto.ProductRequest
import org.example.pc_store.models.dto.ProductResponse

interface ProductRepository {

    fun getAllProducts(): List<ProductResponse>

    fun getProductsByCategoryId(categoryId: Int): List<ProductResponse>

    fun getProductById(id: Int): ProductResponse?

    fun createProduct(productRequest: ProductRequest)

    fun updateProduct(id: Int, productRequest: ProductRequest)

    fun deleteProduct(id: Int): Int

}