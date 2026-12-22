package com.mtfuji.sakura.domain.cart.repositories

import com.mtfuji.sakura.domain.cart.models.CartItemModel
import kotlinx.coroutines.flow.Flow

interface ShoppingCartRepository {
    suspend fun setShoppingCartItems(cartList: List<CartItemModel>)
    suspend fun getShoppingCartItems(): Flow<List<CartItemModel>>
    suspend fun modifyShoppingCartItem(cartItemModel: CartItemModel)
    suspend fun getTotalCost(): Double
}
