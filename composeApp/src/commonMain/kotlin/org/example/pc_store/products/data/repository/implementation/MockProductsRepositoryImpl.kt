package org.example.pc_store.products.data.repository.implementation

import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import org.example.pc_store.core.NetworkError
import org.example.pc_store.core.Result
import org.example.pc_store.products.data.model.dto.ProductDto
import org.example.pc_store.products.data.repository.ProductsRepository

private const val BASE_URL = "https://jsonplaceholder.typicode.com"

class MockProductsRepositoryImpl(private val client: HttpClient) : ProductsRepository {

    override suspend fun getAllProducts(): Result<String, NetworkError> {
        val response = client.get("$BASE_URL/todos")
        return Result.Success(response.bodyAsText())
    }

    override suspend fun getProductById(productId: Int): Result<ProductDto, NetworkError> {
        TODO("Not yet implemented")
    }
}