package org.example.pc_store.repositories

import org.example.pc_store.models.dto.ShoppingCartRequest
import org.example.pc_store.models.dto.ShoppingCartResponse

interface ShoppingCartRepository {

    fun getAllCarts(): List<ShoppingCartResponse>

    fun getCartById(id: Int): ShoppingCartResponse

    fun getCartByUserId(userId: Int): ShoppingCartResponse

    fun createCart(userId: Int)

    fun addItemToCart(cartItemRequest: ShoppingCartRequest, cartId: Int)

    // FUCK UPDATES
    fun updateQuantity(itemId: Int, newQuantity: Int)

    fun deleteItemFromCart(cartItemId: Int): Int

    fun deleteCart(cartId: Int)

}