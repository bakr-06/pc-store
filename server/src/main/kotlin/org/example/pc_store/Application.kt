package org.example.pc_store

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.pc_store.models.db.*
import org.example.pc_store.routes.categoryRoutes
import org.example.pc_store.routes.productRoutes
import org.example.pc_store.services.CategoryService
import org.example.pc_store.services.ProductService
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.Slf4jSqlDebugLogger
import org.jetbrains.exposed.sql.addLogger
import org.jetbrains.exposed.sql.transactions.transaction
import org.koin.ktor.ext.inject

fun main() {
    Database.connect(
        "jdbc:postgresql://localhost:5432/postgres",
        user = "bakr",
        password = System.getenv("DATABASE_PASSWORD")
    )
    transaction {
        SchemaUtils.create(
            UserTable, UserPaymentMethodTable, PaymentTypeTable, AddressTable, CountryTable, OrderTable, OrderLineTable, OrderStatusTable,
            ShippingMethod, ProductConfigurationTable, ShoppingCartTable, UserReviewTable,
        )
        addLogger(Slf4jSqlDebugLogger)
    }
    embeddedServer(Netty, port = SERVER_PORT, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    configureKoin()
    configureSerialization()

    val productService by inject<ProductService>()
    productRoutes(productService)

    val categoryService by inject<CategoryService>()
    categoryRoutes(categoryService)

    routing {
        get("/") {
            call.respondText("Ktor: ${Greeting().greet()}")
        }
    }
}
