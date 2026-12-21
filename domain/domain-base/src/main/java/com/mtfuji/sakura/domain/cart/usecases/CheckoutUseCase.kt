package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.domain.cart.models.CheckOutPricesModel

interface CheckoutUseCase {
    suspend fun execute(): CheckOutPricesModel
}
