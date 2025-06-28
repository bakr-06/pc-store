package org.example.pc_store.models

import sun.java2d.loops.CustomComponent

sealed class Prebuilt (
    id: Long,
    name: String,
    description: String,
    price: Float,
    stock: Int
) : Product(id, name, description, price, stock) {
    class Brand(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        brand: String,
        cpu: Component.Cpu,
        motherboard: Component.Motherboard,
        gpu: Component.Gpu,
        memory: List<Component.Memory>,
        storage: List<Component.Storage>,
        cooler: Component.Cooler,
        powerSupply: Component.PowerSupply,
        case: Component.Case,
        monitor: Component.Monitor
    )
    class Custom(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        cpu: Component.Cpu,
        motherboard: Component.Motherboard,
        gpu: Component.Gpu,
        memory: List<Component.Memory>,
        storage: List<Component.Storage>,
        cooler: Component.Cooler,
        powerSupply: Component.PowerSupply,
        case: Component.Case,
        monitor: Component.Monitor
    )
}