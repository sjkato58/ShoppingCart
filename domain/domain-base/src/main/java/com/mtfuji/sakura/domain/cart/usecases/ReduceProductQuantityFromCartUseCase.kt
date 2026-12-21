package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.data.shop.models.ProductDataModel

interface ReduceProductQuantityFromCartUseCase {
    suspend fun execute(productDataModel: ProductDataModel, quantity: Int = 1)
}
