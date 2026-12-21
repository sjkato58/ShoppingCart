package com.mtfuji.sakura.data.shop.sources.remote

import com.mtfuji.sakura.data.shop.dto.ApiProductDto

interface ShopRemoteDataSource {
    suspend fun loadShopData(): List<ApiProductDto>
}
