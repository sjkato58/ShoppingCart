package com.mtfuji.sakura.data.shop.mappers

import com.mtfuji.sakura.data.shop.dto.ApiProductDto
import com.mtfuji.sakura.domain.shop.models.ProductModel

fun ApiProductDto.toDomainModel(): ProductModel = ProductModel(
    id = id,
    name = name,
    price = price,
    description = description,
    imageUrl = imageUrl,
    category = category
)

fun List<ApiProductDto>.toDomainModel(): List<ProductModel> = map { item ->
    item.toDomainModel()
}

fun ProductModel.toDataDto(): ApiProductDto = ApiProductDto(
    id = id,
    name = name,
    price = price,
    description = description,
    imageUrl = imageUrl,
    category = category
)
