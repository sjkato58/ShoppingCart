package com.mtfuji.sakura.data.shop.repositories

import com.mtfuji.sakura.data.shop.dto.ApiProductDto

interface ShoppingItemsRepository {
    suspend fun getProducts(): List<ApiProductDto>
    suspend fun fetchProducts(): List<ApiProductDto>
}