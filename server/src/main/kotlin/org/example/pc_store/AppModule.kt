package org.example.pc_store

import org.example.pc_store.repositories.CategoryRepository
import org.example.pc_store.repositories.OrderRepository
import org.example.pc_store.repositories.ProductRepository
import org.example.pc_store.repositories.ShoppingCartRepository
import org.example.pc_store.repositories.UserRepository
import org.example.pc_store.repositories.implementation.CategoryRepositoryImpl
import org.example.pc_store.repositories.implementation.OrderRepositoryImpl
import org.example.pc_store.repositories.implementation.ProductRepositoryImpl
import org.example.pc_store.repositories.implementation.ShoppingCartRepositoryImpl
import org.example.pc_store.repositories.implementation.UserRepositoryImpl
import org.example.pc_store.services.AuthService
import org.example.pc_store.services.CategoryService
import org.example.pc_store.services.OrderService
import org.example.pc_store.services.ProductService
import org.example.pc_store.services.ShoppingCartService
import org.example.pc_store.services.UserService
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val appModule = module {
    single {
        JwtConfig(
            secret = getProperty("jwt.secret"),
            issuer = getProperty("jwt.issuer"),
            audience = getProperty("jwt.audience"),
            expiryDays = 365
        )
    }
    singleOf(::ProductRepositoryImpl) { bind<ProductRepository>() }
    singleOf(::ProductService)
    singleOf(::CategoryRepositoryImpl) { bind<CategoryRepository>() }
    singleOf(::CategoryService)
    singleOf(::OrderRepositoryImpl) { bind<OrderRepository>() }
    singleOf(::OrderService)
    singleOf(::UserRepositoryImpl) { bind<UserRepository>() }
    singleOf(::UserService)
    singleOf(::AuthService)
    singleOf(::ShoppingCartRepositoryImpl) { bind<ShoppingCartRepository>() }
    singleOf(::ShoppingCartService)
}