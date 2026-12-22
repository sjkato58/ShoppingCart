package com.mtfuji.sakura.domain.cart.usecases

interface GetCartTotalCostUseCase {
    suspend fun execute(): Double
}
