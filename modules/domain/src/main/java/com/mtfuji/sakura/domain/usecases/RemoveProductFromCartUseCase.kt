package com.mtfuji.sakura.domain.usecases

import com.mtfuji.sakura.data.shop.models.ProductDataModel

interface RemoveProductFromCartUseCase {
    suspend fun execute(productDataModel: ProductDataModel)
}
