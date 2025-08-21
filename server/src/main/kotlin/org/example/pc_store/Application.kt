package org.example.pc_store

import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.netty.EngineMain
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.pc_store.models.db.*
import org.example.pc_store.routes.categoryRoutes
import org.example.pc_store.routes.orderRoutes
import org.example.pc_store.routes.productRoutes
import org.example.pc_store.routes.userRoutes
import org.example.pc_store.services.CategoryService
import org.example.pc_store.services.OrderService
import org.example.pc_store.services.ProductService
import org.example.pc_store.services.UserService
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.Slf4jSqlDebugLogger
import org.jetbrains.exposed.sql.addLogger
import org.jetbrains.exposed.sql.transactions.transaction
import org.koin.ktor.ext.inject

// TODO: Added Result wrapper class to all methods
fun main(args: Array<String>) = EngineMain.main(args)

fun Application.module() {
    configureKoin()
    configureSerialization()
    configureAuth()
    configureDatabase()

    val productService by inject<ProductService>()
    productRoutes(productService)

    val categoryService by inject<CategoryService>()
    categoryRoutes(categoryService)

    val orderService by inject<OrderService>()
    orderRoutes(orderService)

    val userService by inject<UserService>()
    userRoutes(userService)

    routing {
        authenticate {
            get("/") {
                val id = call.principal<JWTPrincipal>()!!.payload.getClaim("userId").asString()
                val message = "Ktor: ${Greeting().greet()}, $id"
                call.respondText(message)
            }
        }
    }
}

fun configureDatabase() {
    Database.connect(
        "jdbc:postgresql://localhost:5432/postgres",
        user = "bakr",
        password = System.getenv("DATABASE_PASSWORD")
    )
    transaction {
        SchemaUtils.create(
            UserTable,
            UserPaymentMethodTable,
            PaymentTypeTable,
            AddressTable,
            CountryTable,
            OrderTable,
            OrderLineTable,
            OrderStatusTable,
            ShippingMethod,
            ProductConfigurationTable,
            ShoppingCartTable,
            UserReviewTable,
        )
        addLogger(Slf4jSqlDebugLogger)
    }
}