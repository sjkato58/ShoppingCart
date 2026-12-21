package com.mtfuji.sakura.data.cart.di

import com.mtfuji.sakura.data.cart.repositories.CartRepository
import com.mtfuji.sakura.data.cart.repositories.CartRepositoryImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val cartDataModule = module {
    singleOf(::CartRepositoryImpl).bind<CartRepository>()
}
