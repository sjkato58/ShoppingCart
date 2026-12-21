package com.mtfuji.sakura.data.cart.repositories

import com.mtfuji.sakura.data.cart.dto.ApiCartItemDto
import kotlinx.coroutines.flow.Flow

interface ShoppingCartRepository {
    suspend fun setShoppingCartItems(cartList: List<ApiCartItemDto>)
    suspend fun getShoppingCartItems(): Flow<List<ApiCartItemDto>>
    suspend fun modifyShoppingCartItem(cartItemModel: ApiCartItemDto)
    suspend fun getTotalCost(): Double
}