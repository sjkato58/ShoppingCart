package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.domain.cart.models.CartItemModel

interface GetCartItemsUseCase {
    suspend fun execute(): List<CartItemModel>
}
