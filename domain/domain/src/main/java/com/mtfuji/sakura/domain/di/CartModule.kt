package com.mtfuji.sakura.domain.di

import com.mtfuji.sakura.domain.cart.usecases.AddProductToCartUseCase
import com.mtfuji.sakura.domain.cart.usecases.AddProductToCartUseCaseImpl
import com.mtfuji.sakura.domain.cart.usecases.GetCartItemsUseCase
import com.mtfuji.sakura.domain.cart.usecases.GetCartItemsUseCaseImpl
import com.mtfuji.sakura.domain.cart.usecases.GetCartTotalCostUseCase
import com.mtfuji.sakura.domain.cart.usecases.GetCartTotalCostUseCaseImpl
import com.mtfuji.sakura.domain.cart.usecases.RemoveProductFromCartUseCase
import com.mtfuji.sakura.domain.cart.usecases.RemoveProductFromCartUseCaseImpl
import com.mtfuji.sakura.domain.cart.usecases.ReduceProductQuantityFromCartUseCase
import com.mtfuji.sakura.domain.cart.usecases.ReduceProductQuantityFromCartUseCaseImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val cartUseCaseModule = module {
    singleOf(::AddProductToCartUseCaseImpl).bind<AddProductToCartUseCase>()
    singleOf(::GetCartItemsUseCaseImpl).bind<GetCartItemsUseCase>()
    singleOf(::GetCartTotalCostUseCaseImpl).bind<GetCartTotalCostUseCase>()
    singleOf(::RemoveProductFromCartUseCaseImpl).bind<RemoveProductFromCartUseCase>()
    singleOf(::ReduceProductQuantityFromCartUseCaseImpl).bind<ReduceProductQuantityFromCartUseCase>()
}
