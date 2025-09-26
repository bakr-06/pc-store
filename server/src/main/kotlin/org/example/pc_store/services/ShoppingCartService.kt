package org.example.pc_store.services

import org.example.pc_store.models.dto.ShoppingCartRequest
import org.example.pc_store.models.dto.ShoppingCartResponse
import org.example.pc_store.repositories.ShoppingCartRepository
import org.jetbrains.exposed.sql.transactions.transaction

class ShoppingCartService(private val repository: ShoppingCartRepository) {

    fun getAllCarts(): List<ShoppingCartResponse> = transaction {
        repository.getAllCarts()
    }

    fun getCartById(id: Int): ShoppingCartResponse = transaction {
        repository.getCartById(id)
    }

    fun getCartByUserId(userId: Int) = transaction {
        repository.getCartByUserId(userId)
    }

    fun createCart(userId: Int) = transaction {
        repository.createCart(userId)
    }

    fun addItemToShoppingCart(cartItemRequest: ShoppingCartRequest) = transaction {
        repository.addItemToCart(cartItemRequest)
    }

    fun deleteItemFromCart(cartItemId: Int) = transaction {
        repository.deleteItemFromCart(cartItemId)
    }

    fun deleteCart(id: Int) = transaction {
        repository.deleteCart(id)
    }

}