package org.example.pc_store

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.pc_store.models.db.*
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction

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
    println("hello")
    transaction {
        UserTable.selectAll().forEach { println("${it::class}: $it") }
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
