package com.mtfuji.sakura.data.shop.dto

import kotlinx.serialization.Serializable

@Serializable
data class ApiProductDto(
    val id: String,
    val name: String,
    val price: Double,
    val description: String,
    val imageUrl: String,
    val category: String
)
