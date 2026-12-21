package com.mtfuji.sakura.data.shop.models

import kotlinx.serialization.Serializable

@Serializable
data class ProductDataModel(
    val id: String,
    val name: String,
    val price: Double,
    val description: String,
    val imageUrl: String,
    val category: String
)