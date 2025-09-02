package org.example.pc_store

import io.ktor.server.application.*
import org.koin.fileProperties
import org.koin.ktor.ext.getProperty
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger
import kotlin.collections.mapOf

fun Application.configureKoin() {
    install(Koin) {
        slf4jLogger()
        modules(appModule)
        properties(
            mapOf(
                "jwt.secret" to environment.config.property("jwt.secret").getString(),
                "jwt.issuer" to environment.config.property("jwt.issuer").getString(),
                "jwt.audience" to environment.config.property("jwt.audience").getString(),
            )
        )
    }
}