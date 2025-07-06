package org.example.pc_store

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.pc_store.db.tables.Address
import org.example.pc_store.db.tables.Country
import org.example.pc_store.db.tables.OrderLine
import org.example.pc_store.db.tables.OrderStatus
import org.example.pc_store.db.tables.PaymentType
import org.example.pc_store.db.tables.ProductConfiguration
import org.example.pc_store.db.tables.ShippingMethod
import org.example.pc_store.db.tables.ShopOrder
import org.example.pc_store.db.tables.ShoppingCart
import org.example.pc_store.db.tables.User
import org.example.pc_store.db.tables.UserPaymentMethod
import org.example.pc_store.db.tables.UserReview
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.Slf4jSqlDebugLogger
import org.jetbrains.exposed.sql.addLogger
import org.jetbrains.exposed.sql.transactions.transaction

fun main() {
    Database.connect(
        "jdbc:postgresql://localhost:5432/postgres",
        user = "bakr",
        password = System.getenv("DATABASE_PASSWORD")
    )
    transaction {
        SchemaUtils.create(
            User, UserPaymentMethod, PaymentType, Address, Country, ShopOrder, OrderLine, OrderStatus,
            ShippingMethod, ProductConfiguration, ShoppingCart, UserReview,
        )
        addLogger(Slf4jSqlDebugLogger)
    }
    embeddedServer(Netty, port = SERVER_PORT, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    configureSerialization()
    routing {
        get("/") {
            call.respondText("Ktor: ${Greeting().greet()}")
        }
    }
}
