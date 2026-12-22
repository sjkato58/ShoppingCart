package com.mtfuji.sakura.data.cart.repositories

import com.mtfuji.sakura.data.cart.mappers.toDataDto
import com.mtfuji.sakura.data.cart.mappers.toDomainModel
import com.mtfuji.sakura.data.cart.sources.local.ShoppingCartLocalDataSource
import com.mtfuji.sakura.domain.cart.models.CartItemModel
import com.mtfuji.sakura.domain.cart.repositories.ShoppingCartRepository
import com.mtfuji.sakura.utilities.DispatcherProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class ShoppingCartRepositoryImpl(
    private val dispatcherProvider: DispatcherProvider,
    private val shoppingCartLocalDataSource: ShoppingCartLocalDataSource
): ShoppingCartRepository {
    override suspend fun setShoppingCartItems(cartList: List<CartItemModel>) {
        withContext(dispatcherProvider.io) {
            shoppingCartLocalDataSource.setShoppingCartData(cartList.toDataDto())
        }
    }

    override suspend fun getShoppingCartItems(): Flow<List<CartItemModel>> {
        return withContext(dispatcherProvider.io) {
            shoppingCartLocalDataSource.getShoppingCartData().map { items ->
                items.toDomainModel()
            }
        }
    }

    override suspend fun modifyShoppingCartItem(cartItemModel: CartItemModel) {
        withContext(dispatcherProvider.io) {
            shoppingCartLocalDataSource.updateShoppingCartItem(cartItemModel.toDataDto())
        }
    }

    override suspend fun getTotalCost(): Double {
        return withContext(dispatcherProvider.io) {
            shoppingCartLocalDataSource.getShoppingCartData().first()
                .sumOf { it.product.price * it.quantity }
        }
    }
}
