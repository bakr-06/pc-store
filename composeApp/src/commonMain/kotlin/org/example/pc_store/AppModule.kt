package org.example.pc_store

import io.github.aakira.napier.Napier
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import org.example.pc_store.products.data.repository.ProductsRepository
import org.example.pc_store.products.data.repository.implementation.MockProductsRepositoryImpl
import org.example.pc_store.products.presentation.ProductsViewModel
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module


val appModule = module {
    single {
        HttpClient(CIO) {
            install(Logging) {
                logger = object : Logger {
                    override fun log(message: String) {
                        Napier.v(
                            tag = "HTTP Client",
                            throwable = null,
                            message = message
                        )
                    }
                }
                level = LogLevel.ALL
            }
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                })
            }
        }
    }
    singleOf(::MockProductsRepositoryImpl) { bind<ProductsRepository>() }
    viewModelOf(::ProductsViewModel)
}