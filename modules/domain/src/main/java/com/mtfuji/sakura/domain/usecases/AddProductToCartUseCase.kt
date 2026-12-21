package com.mtfuji.sakura.domain.usecases

import com.mtfuji.sakura.data.shop.models.ProductDataModel

interface AddProductToCartUseCase {
    suspend fun execute(productDataModel: ProductDataModel, quantity: Int)
}
