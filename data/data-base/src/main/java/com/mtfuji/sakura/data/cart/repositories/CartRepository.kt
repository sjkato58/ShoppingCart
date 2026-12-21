package com.mtfuji.sakura.data.cart.repositories

import com.mtfuji.sakura.data.cart.models.CartItemModel
import com.mtfuji.sakura.data.shop.models.ProductDataModel

interface CartRepository {
    suspend fun addProduct(productDataModel: ProductDataModel, quantity: Int = 1)
    suspend fun removeProduct(productDataModel: ProductDataModel)
    suspend fun reduceProductQuantity(productDataModel: ProductDataModel, quantity: Int = 1)
    suspend fun getTotalCost(): Double
    suspend fun getItems(): List<CartItemModel>
}
