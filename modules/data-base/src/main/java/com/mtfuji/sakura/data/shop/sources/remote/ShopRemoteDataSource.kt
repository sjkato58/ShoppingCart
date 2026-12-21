package com.mtfuji.sakura.data.shop.sources.remote

import com.mtfuji.sakura.data.shop.models.ApiProductModel

interface ShopRemoteDataSource {
    suspend fun loadShopData(): List<ApiProductModel>
}
