package com.mtfuji.sakura.data.cart.mappers

import com.mtfuji.sakura.data.cart.dto.ApiCartItemDto
import com.mtfuji.sakura.data.shop.mappers.toDataDto
import com.mtfuji.sakura.data.shop.mappers.toDomainModel
import com.mtfuji.sakura.domain.cart.models.CartItemModel

fun ApiCartItemDto.toDomainModel(): CartItemModel = CartItemModel(
    product = product.toDomainModel(),
    quantity = quantity
)

fun List<ApiCartItemDto>.toDomainModel(): List<CartItemModel> = map { item ->
    item.toDomainModel()
}

fun CartItemModel.toDataDto(): ApiCartItemDto = ApiCartItemDto(
    product = product.toDataDto(),
    quantity = quantity
)

fun List<CartItemModel>.toDataDto(): List<ApiCartItemDto> = map { item ->
    item.toDataDto()
}
