package com.mtfuji.sakura.data.cart.sources.local

import com.mtfuji.sakura.data.cart.dto.ApiCartItemDto
import kotlinx.coroutines.flow.Flow

interface ShoppingCartLocalDataSource {
    suspend fun setShoppingCartData(productList: List<ApiCartItemDto>)
    suspend fun getShoppingCartData(): Flow<List<ApiCartItemDto>>
    suspend fun updateShoppingCartItem(cartItem: ApiCartItemDto)
}
