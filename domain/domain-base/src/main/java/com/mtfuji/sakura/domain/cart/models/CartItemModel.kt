package com.mtfuji.sakura.domain.cart.models

import com.mtfuji.sakura.domain.shop.models.ProductModel

data class CartItemModel(
    val product: ProductModel,
    var quantity: Int
)
