package org.example.pc_store.products.data.repository

import org.example.pc_store.core.NetworkError
import org.example.pc_store.core.Result
import org.example.pc_store.products.data.model.dto.ProductDto

interface ProductsRepository {

    suspend fun getAllProducts(): Result<String, NetworkError>

    suspend fun getProductById(productId: Int): Result<ProductDto, NetworkError>

}