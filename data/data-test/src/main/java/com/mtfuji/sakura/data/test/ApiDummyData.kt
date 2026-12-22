package com.mtfuji.sakura.data.test

import com.mtfuji.sakura.data.cart.dto.ApiCartItemDto
import com.mtfuji.sakura.data.shop.dto.ApiProductDto

const val API_CATEGORY_FRUIT = "Fruit"
const val API_CATEGORY_VEGETABLE = "Vegetable"
const val API_CATEGORY_CRISP = "Crisp"
const val API_CATEGORY_SANDWICH = "Sandwich"

val appleApiProductDto = ApiProductDto(
    id = "12345",
    name = "Apple",
    price = 0.75,
    description = "Pink Lady",
    imageUrl = "misc",
    category = API_CATEGORY_FRUIT
)

val bananaApiProductDto = ApiProductDto(
    id = "23451",
    name = "Banana",
    price = 1.25,
    description = "Pack of 5, Organic",
    imageUrl = "misc",
    category = API_CATEGORY_FRUIT
)

val carrotApiProductDto = ApiProductDto(
    id = "34512",
    name = "Carrot",
    price = 0.25,
    description = "single, Organic",
    imageUrl = "misc",
    category = API_CATEGORY_VEGETABLE
)

val seaSaltStrollerApiProductDto = ApiProductDto(
    id = "45123",
    name = "Sea Salt Stroller",
    price = 1.0,
    description = "Artificial Goodness",
    imageUrl = "misc",
    category = API_CATEGORY_CRISP
)

val baconLettuceTomatoApiProductDto = ApiProductDto(
    id = "51234",
    name = "Bacon Lettuce Tomato Sandwich",
    price = 2.5,
    description = "Tis a Sandwich.  Yum",
    imageUrl = "misc",
    category = API_CATEGORY_SANDWICH
)

val appleApiCartItemDto = ApiCartItemDto(
    product = appleApiProductDto,
    quantity = 1
)
