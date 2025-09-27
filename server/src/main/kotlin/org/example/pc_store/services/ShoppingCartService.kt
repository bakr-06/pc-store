package org.example.pc_store.services

import io.ktor.server.plugins.BadRequestException
import org.example.pc_store.models.db.ShoppingCartItemTable.cartId
import org.example.pc_store.models.dto.ShoppingCartRequest
import org.example.pc_store.models.dto.ShoppingCartResponse
import org.example.pc_store.repositories.ShoppingCartRepository
import org.jetbrains.exposed.exceptions.ExposedSQLException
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

    fun addItemToShoppingCart(cartItemRequest: ShoppingCartRequest, userId: Int) = transaction {
        val cartId = getCartByUserId(userId).id
        try {
            repository.addItemToCart(cartItemRequest, cartId)
        } catch (e: ExposedSQLException) {
            throw BadRequestException("Invalid item id")
        }
    }

    fun deleteItemFromCart(cartItemId: Int) = transaction {
        if (repository.deleteItemFromCart(cartItemId) == 0) {
            throw BadRequestException("Item with id $cartItemId was not found")
        }
    }

    fun deleteCart(id: Int) = transaction {
        repository.deleteCart(id)
    }

}