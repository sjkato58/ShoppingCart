package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.domain.shop.models.ProductModel

interface AddProductToCartUseCase {
    suspend fun execute(productModel: ProductModel, quantity: Int)
}
