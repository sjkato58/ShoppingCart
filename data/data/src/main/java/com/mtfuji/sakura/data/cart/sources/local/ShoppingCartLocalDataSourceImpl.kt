package com.mtfuji.sakura.data.cart.sources.local

import com.mtfuji.sakura.data.cart.dto.ApiCartItemDto
import com.mtfuji.sakura.utilities.DispatcherProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext

class ShoppingCartLocalDataSourceImpl(
    private val dispatcherProvider: DispatcherProvider
): ShoppingCartLocalDataSource {
    private val _items = MutableStateFlow<List<ApiCartItemDto>>(emptyList())
    private val items: StateFlow<List<ApiCartItemDto>> = _items.asStateFlow()

    override suspend fun setShoppingCartData(productList: List<ApiCartItemDto>) {
        withContext(dispatcherProvider.io) {
            _items.value = productList
        }
    }

    override suspend fun getShoppingCartData(): Flow<List<ApiCartItemDto>>
        = withContext(dispatcherProvider.io) {
            items
        }

    override suspend fun updateShoppingCartItem(cartItem: ApiCartItemDto) {
        withContext(dispatcherProvider.io) {
            _items.value = _items.value.map {
                if (it.product.id == cartItem.product.id) {
                    cartItem
                } else it
            }
        }
    }
}
