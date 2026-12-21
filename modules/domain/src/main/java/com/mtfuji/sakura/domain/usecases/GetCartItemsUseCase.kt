package com.mtfuji.sakura.domain.usecases

import com.mtfuji.sakura.data.cart.models.CartItemModel

interface GetCartItemsUseCase {
    suspend fun execute(): List<CartItemModel>
}
