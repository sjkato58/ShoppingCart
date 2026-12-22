package com.mtfuji.sakura.data.shop.sources.local

import com.mtfuji.sakura.data.shop.dto.ApiProductDto

interface ShopLocalDataSource {
    suspend fun setShoppingData(productList: List<ApiProductDto>)
    suspend fun getShoppingData(): List<ApiProductDto>
}
