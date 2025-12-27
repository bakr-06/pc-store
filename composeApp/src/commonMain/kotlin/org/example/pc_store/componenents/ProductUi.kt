package org.example.pc_store.componenents

data class ProductUi(
    val id: Int,
    val name: String,
    val price: String,
    val image: String,
    val category: String
)

val products = listOf(
    ProductUi(
        id = 1,
        name = "NVIDIA GeForce RTX 4080 Graphics Card",
        price = "Rp. 15.999.000",
        image = "https://images.unsplash.com/photo-1658673847785-08f1738116f8?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHNlYXJjaHwxfHxncmFwaGljcyUyMGNhcmQlMjBHUFV8ZW58MXx8fHwxNzY1OTkwMDYxfDA&ixlib=rb-4.1.0&q=80&w=1080",
        category = "GPU"
    ),
    ProductUi(
        id = 2,
        name = "Intel Core i9-14900K Processor 24 Cores",
        price = "Rp. 8.499.000",
        image = "https://images.unsplash.com/photo-1588732283387-96e6650e7fae?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHxjb21wdXRlciUyMHByb2Nlc3NvciUyMENQVXxlbnwxfHx8fDE3NjU5OTAwNjF8MA&ixlib=rb-4.1.0&q=80&w=1080",
        category = "CPU"
    ),
    ProductUi(
        id = 3,
        name = "Corsair Vengeance DDR5 RAM 32GB Kit",
        price = "Rp. 2.299.000",
        image = "https://images.unsplash.com/photo-1672165407836-4c376e7d72c7?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHNlYXJjaHwxfHxSQU0lMjBtZW1vcnklMjBjb21wdXRlcnxlbnwxfHx8fDE3NjU5OTUxOTB8MA&ixlib=rb-4.1.0&q=80&w=1080",
        category = "Memory"
    ),
    ProductUi(
        id = 4,
        name = "Samsung 990 PRO SSD 2TB NVMe",
        price = "Rp. 3.799.000",
        image = "https://images.unsplash.com/photo-1756836857559-4c8161fe07f3?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHxTU0QlMjBzdG9yYWdlJTIwZHJpdmV8ZW58MXx8fHwxNzY1OTkwMDYyfDA&ixlib=rb-4.1.0&q=80&w=1080",
        category = "Storage"
    ),
    ProductUi(
        id = 5,
        name = "ASUS ROG Strix Z790 Motherboard ATX",
        price = "Rp. 5.499.000",
        image = "https://images.unsplash.com/photo-1562408590-e32931084e23?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHxjb21wdXRlciUyMG1vdGhlcmJvYXJkfGVufDF8fHx8MTc2NTkxMzA0M3ww&ixlib=rb-4.1.0&q=80&w=1080",
        category = "Motherboard"
    ),
    ProductUi(
        id = 5,
        name = "ASUS ROG Strix Z790 Motherboard ATX",
        price = "Rp. 5.499.000",
        image = "https://images.unsplash.com/photo-1562408590-e32931084e23?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHxjb21wdXRlciUyMG1vdGhlcmJvYXJkfGVufDF8fHx8MTc2NTkxMzA0M3ww&ixlib=rb-4.1.0&q=80&w=1080",
        category = "Motherboard"
    ),
    ProductUi(
        id = 5,
        name = "ASUS ROG Strix Z790 Motherboard ATX",
        price = "Rp. 5.499.000",
        image = "https://images.unsplash.com/photo-1562408590-e32931084e23?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHxjb21wdXRlciUyMG1vdGhlcmJvYXJkfGVufDF8fHx8MTc2NTkxMzA0M3ww&ixlib=rb-4.1.0&q=80&w=1080",
        category = "Motherboard"
    ),
    ProductUi(
        id = 5,
        name = "ASUS ROG Strix Z790 Motherboard ATX",
        price = "Rp. 5.499.000",
        image = "https://images.unsplash.com/photo-1562408590-e32931084e23?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHxjb21wdXRlciUyMG1vdGhlcmJvYXJkfGVufDF8fHx8MTc2NTkxMzA0M3ww&ixlib=rb-4.1.0&q=80&w=1080",
        category = "Motherboard"
    ),
    ProductUi(
        id = 5,
        name = "ASUS ROG Strix Z790 Motherboard ATX",
        price = "Rp. 5.499.000",
        image = "https://images.unsplash.com/photo-1562408590-e32931084e23?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHxjb21wdXRlciUyMG1vdGhlcmJvYXJkfGVufDF8fHx8MTc2NTkxMzA0M3ww&ixlib=rb-4.1.0&q=80&w=1080",
        category = "Motherboard"
    ),
    ProductUi(
        id = 5,
        name = "ASUS ROG Strix Z790 Motherboard ATX",
        price = "Rp. 5.499.000",
        image = "https://images.unsplash.com/photo-1562408590-e32931084e23?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHxjb21wdXRlciUyMG1vdGhlcmJvYXJkfGVufDF8fHx8MTc2NTkxMzA0M3ww&ixlib=rb-4.1.0&q=80&w=1080",
        category = "Motherboard"
    ),
    ProductUi(
        id = 5,
        name = "ASUS ROG Strix Z790 Motherboard ATX",
        price = "Rp. 5.499.000",
        image = "https://images.unsplash.com/photo-1562408590-e32931084e23?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHxjb21wdXRlciUyMG1vdGhlcmJvYXJkfGVufDF8fHx8MTc2NTkxMzA0M3ww&ixlib=rb-4.1.0&q=80&w=1080",
        category = "Motherboard"
    ),
    ProductUi(
        id = 5,
        name = "ASUS ROG Strix Z790 Motherboard ATX",
        price = "Rp. 5.499.000",
        image = "https://images.unsplash.com/photo-1562408590-e32931084e23?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHxjb21wdXRlciUyMG1vdGhlcmJvYXJkfGVufDF8fHx8MTc2NTkxMzA0M3ww&ixlib=rb-4.1.0&q=80&w=1080",
        category = "Motherboard"
    ),
    ProductUi(
        id = 5,
        name = "ASUS ROG Strix Z790 Motherboard ATX",
        price = "Rp. 5.499.000",
        image = "https://images.unsplash.com/photo-1562408590-e32931084e23?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHxjb21wdXRlciUyMG1vdGhlcmJvYXJkfGVufDF8fHx8MTc2NTkxMzA0M3ww&ixlib=rb-4.1.0&q=80&w=1080",
        category = "Motherboard"
    ),
    ProductUi(
        id = 6,
        name = "Corsair K95 RGB Mechanical Keyboard",
        price = "Rp. 2.899.000",
        image = "https://images.unsplash.com/photo-1612198188060-c7c2a3b66eae?crop=entropy&cs=tinysrgb&fit=max&fm=jpg&ixid=M3w3Nzg4Nzd8MHwxfHxnYW1pbmclMjBrZXlib2FyZHxlbnwxfHx8fDE3NjU4OTM0Mjd8MA&ixlib=rb-4.1.0&q=80&w=1080",
        category = "Peripherals"
    )
)
