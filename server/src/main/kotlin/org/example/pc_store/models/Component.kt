package org.example.pc_store.models

sealed class Component(
    id: Long,
    name: String,
    description: String,
    price: Float,
    // val image: Image,
    stock: Int,
): Product(id, name, description, price, stock) {
    class Cpu(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        manufacturer: String,
        model: String,
        socket: String,
        coreCount: Int,
        threadCount: Int,
        frequency: Float,
        generation: Int,
    ) : Component(id, name, description, price, stock)

    class Gpu(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        gpuManufacturer: String,
        manufacturer: String,
        model: String,
        memory: Int,
        memoryType: String,
    ) : Component(id, name, description, price, stock)

    class Memory(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        manufacturer: String,
        model: String,
        capacity: Int,
        type: String,
        frequency: Int,
        casLatency: Int,
    ) : Component(id, name, description, price, stock)

    class Storage(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        manufacturer: String,
        model: String,
        capacity: Int,
        connection: String,
        readSpeed: Int,
        writeSpeed: Int,
    ) : Component(id, name, description, price, stock)

    class Motherboard(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        manufacturer: String,
        model: String,
        socket: String,
        chipset: String,
        cpuSupport: String,
        formFactor: MbFormFactor,
        memoryType: String,
        maximumMemoryCapacity: Int,
        wifiSupport: Boolean,
    ) : Component(id, name, description, price, stock)

    class PowerSupply(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        manufacturer: String,
        model: String,
        power: Int,
        efficiency: String,
        modularity: Modularity
    ) : Component(id, name, description, price, stock)

    sealed class Cooler(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int
    ) : Component(id, name, description, price, stock) {
        class AirCooler(
            id: Long,
            name: String,
            description: String,
            price: Float,
            stock: Int,
            manufacturer: String,
            model: String,
            height: Int,
            tower: CoolerTower,
            includedFan: Fan
        ) : Cooler(id, name, description, price, stock)

        class WaterCooler(
            id: Long,
            name: String,
            description: String,
            price: Float,
            stock: Int,
            manufacturer: String,
            model: String,
            radiatorSize: Int,
            fansIncluded: List<Fan>,
        ) : Cooler(id, name, description, price, stock)
    }

    class Fan(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        manufacturer: String,
        size: Int,
        rgb: FanRgb
    ) : Component(id, name, description, price, stock)

    class Case(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        manufacturer: String,
        model: String,
        size: CaseSize
    ) : Component(id, name, description, price, stock)

    class Monitor(
        id: Long,
        name: String,
        description: String,
        price: Float,
        stock: Int,
        manufacturer: String,
        model: String,
        size: Int,
        refreshRate: Int,
        isFlat: Boolean,
        panelType: PanelType,
        resolution: Pair<Int, Int>,
        responseTime: Int,
        brightness: Int,
        builtInSpeakers: Boolean,
    ) : Component(id, name, description, price, stock)
}

enum class PanelType {
    TN,
    VA,
    IPS,
    OLED
}

enum class CaseSize {
    FULL_TOWER,
    MID_TOWER,
    MINI_ITX
}

enum class FanRgb {
    ARGB,
    RGB,
    NO_RGB
}

enum class CoolerTower {
    SINGLE_TOWER,
    DUAL_TOWER
}

enum class Modularity {
    FULLY,
    SEMI,
    NON

}

enum class MbFormFactor {
    M_ITX,
    M_ATX,
    ATX,
    E_ATX
}
