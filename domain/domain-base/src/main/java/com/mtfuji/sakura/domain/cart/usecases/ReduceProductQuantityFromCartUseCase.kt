package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.domain.shop.models.ProductModel

interface ReduceProductQuantityFromCartUseCase {
    suspend fun execute(productModel: ProductModel, quantity: Int = 1)
}
