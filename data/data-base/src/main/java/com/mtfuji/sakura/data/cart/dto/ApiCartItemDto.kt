package com.mtfuji.sakura.data.cart.dto

import com.mtfuji.sakura.data.shop.dto.ApiProductDto

data class ApiCartItemDto(
    val product: ApiProductDto,
    var quantity: Int
)
