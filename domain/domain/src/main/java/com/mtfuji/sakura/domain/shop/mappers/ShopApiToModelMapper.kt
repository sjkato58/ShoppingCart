package com.mtfuji.sakura.domain.shop.mappers

import com.mtfuji.sakura.data.shop.dto.ApiProductDto
import com.mtfuji.sakura.domain.shop.models.ProductModel

fun List<ApiProductDto>.toModel(): List<ProductModel> {
    return this.map {
        ProductModel(
            id = it.id,
            name = it.name,
            price = it.price,
            description = it.description,
            imageUrl = it.imageUrl,
            category = it.category
        )
    }
}
