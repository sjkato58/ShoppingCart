package com.mtfuji.sakura.data.shop.repositories

import com.mtfuji.sakura.data.shop.models.ApiProductModel

interface ShoppingItemsRepository {
    suspend fun getProducts(): List<ApiProductModel>
    suspend fun fetchProducts(): List<ApiProductModel>
}