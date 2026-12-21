package com.mtfuji.sakura.data.cart.models

import com.mtfuji.sakura.data.shop.models.ProductDataModel

data class CartItemModel(
    val product: ProductDataModel,
    var quantity: Int
)