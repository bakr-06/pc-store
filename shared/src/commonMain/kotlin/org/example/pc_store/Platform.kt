package org.example.pc_store

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform