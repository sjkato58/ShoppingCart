package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.domain.shop.models.ProductModel

interface RemoveProductFromCartUseCase {
    suspend fun execute(productModel: ProductModel)
}
