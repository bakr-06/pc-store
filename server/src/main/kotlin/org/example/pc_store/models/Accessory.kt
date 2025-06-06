package org.example.pc_store.models

import java.awt.Color

sealed class Accessory(
    id: Long,
    name: String,
    description: String,
    price: Float,
    stock: Int,
) : Product(id, name, description, price, stock) {
    class Keyboard(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        switches: String,
        color: String,
        formFactor: Float,
        connectivity: Triple<Boolean, Boolean, Boolean>
    ) : Accessory(id, name, description, price, stock)

    class Mouse(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        color: String,
        buttons: Int,
        pollingRate: Int
    ) : Accessory(id, name, description, price, stock)

    class MousePad(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        color: String,
        material: String,
        size: String
    ) : Accessory(id, name, description, price, stock)
}

