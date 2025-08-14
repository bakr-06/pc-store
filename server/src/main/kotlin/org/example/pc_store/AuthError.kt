package org.example.pc_store

enum class AuthError : Error {
    USER_ALREADY_EXISTS,
    USER_NOT_FOUND,
    WRONG_CREDENTIALS,
    UNAUTHORIZED,
    UNKNOWN_ERROR
}