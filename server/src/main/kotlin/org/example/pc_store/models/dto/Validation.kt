package org.example.pc_store.models.dto

fun UserSignupRequest.validate(username: String, password: String) {
    val isUsernameValid = username.isNotBlank() && username.matches(Regex("[a-zA-Z0-9_]*"))
    val isPasswordValid = password.isNotBlank() && password.length > 8 && password.contains(Regex("[^a-zA-Z0-9_]"))
    if (!isUsernameValid && !isPasswordValid) throw IllegalArgumentException("Invalid username or password")
}