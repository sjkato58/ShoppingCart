package com.mtfuji.sakura.domain.cart.repositories

import com.mtfuji.sakura.domain.cart.models.CartItemModel
import com.mtfuji.sakura.domain.shop.models.ProductModel

interface CartRepository {
    suspend fun addProduct(productModel: ProductModel, quantity: Int = 1)
    suspend fun removeProduct(productModel: ProductModel)
    suspend fun reduceProductQuantity(productModel: ProductModel, quantity: Int = 1)
    suspend fun getTotalCost(): Double
    suspend fun getItems(): List<CartItemModel>
}
