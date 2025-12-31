package org.example.pc_store.products.data.repository.implementation

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import org.example.pc_store.core.NetworkError
import org.example.pc_store.core.Result
import org.example.pc_store.products.data.model.dto.ProductDto
import org.example.pc_store.products.data.repository.ProductsRepository

private const val BASEURL = "http://0.0.0.0:8080"

class ProductsRepositoryImpl(private val client: HttpClient) : ProductsRepository {

    override suspend fun getAllProducts(): Result<String, NetworkError> {
        return try {
            Result.Success(client.get("$BASEURL/products").body())
        } catch (e: Exception) {
            currentCoroutineContext().ensureActive()
            Result.Error(NetworkError.UNKNOWN_ERROR)
        }
    }

    override suspend fun getProductById(productId: Int): Result<ProductDto, NetworkError> {
        TODO("Not yet implemented")
    }

}