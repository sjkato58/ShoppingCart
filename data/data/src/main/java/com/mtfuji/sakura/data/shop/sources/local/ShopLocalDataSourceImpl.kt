package com.mtfuji.sakura.data.shop.sources.local

import com.mtfuji.sakura.data.shop.dto.ApiProductDto
import com.mtfuji.sakura.utilities.DispatcherProvider
import kotlinx.coroutines.withContext

class ShopLocalDataSourceImpl(
    private val dispatcherProvider: DispatcherProvider
): ShopLocalDataSource {
    private val items: MutableList<ApiProductDto> = mutableListOf()

    override suspend fun setShoppingData(productList: List<ApiProductDto>) {
        withContext(dispatcherProvider.io) {
            items.clear()
            items.addAll(productList)
        }
    }

    override suspend fun getShoppingData(): List<ApiProductDto>
            = withContext(dispatcherProvider.io) {
                items.toList()
            }
}
