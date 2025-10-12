package org.example.pc_store

import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.pc_store.routes.categoryRoutes
import org.example.pc_store.routes.orderRoutes
import org.example.pc_store.routes.productRoutes
import org.example.pc_store.routes.userRoutes
import org.example.pc_store.services.*
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.Slf4jSqlDebugLogger
import org.jetbrains.exposed.sql.addLogger
import org.jetbrains.exposed.sql.transactions.transaction
import org.koin.ktor.ext.inject

fun main(args: Array<String>) = EngineMain.main(args)

fun Application.module() {
    configureKoin()
    configureSerialization()
    configureAuth()
    configureDatabase()

    // TODO: Implement updates for products
    val productService by inject<ProductService>()
    productRoutes(productService)

    // TODO: Implement updates for categories
    val categoryService by inject<CategoryService>()
    categoryRoutes(categoryService)

    // TODO: Implement updates for orders
    val orderService by inject<OrderService>()
    orderRoutes(orderService)

    // TODO: Implement updates for users
    val userService by inject<UserService>()
    val authService by inject<AuthService>()
    val shoppingCartService by inject<ShoppingCartService>()
    userRoutes(authService, userService, orderService, shoppingCartService)

    routing {
        authenticate {
            get("/") {
                val principal = call.principal<JWTPrincipal>()!!
                val userId = principal.payload.getClaim("userId").asInt()
                val isAdmin = principal.payload.getClaim("isAdmin").asBoolean()
                log.info("User $userId isAdmin $isAdmin")
                call.respondText("Ktor: ${Greeting().greet()} ")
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
        addLogger(Slf4jSqlDebugLogger)
    }
}