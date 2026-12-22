package com.mtfuji.sakura.domain.shop.repositories

import com.mtfuji.sakura.domain.shop.models.ProductModel

interface ShoppingItemsRepository {
    suspend fun getProducts(): List<ProductModel>
    suspend fun fetchProducts(): List<ProductModel>
}
