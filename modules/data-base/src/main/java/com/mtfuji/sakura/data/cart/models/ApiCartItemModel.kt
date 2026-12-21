package com.mtfuji.sakura.data.cart.models

import com.mtfuji.sakura.data.shop.models.ApiProductModel

data class ApiCartItemModel(
    val product: ApiProductModel,
    var quantity: Int
)
