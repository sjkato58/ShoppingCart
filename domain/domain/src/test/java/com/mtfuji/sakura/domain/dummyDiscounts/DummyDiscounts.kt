package com.mtfuji.sakura.domain.dummyDiscounts

import com.mtfuji.sakura.domain.test.appleProductDataModel
import com.mtfuji.sakura.domain.test.baconLettuceTomatoProductDataModel
import com.mtfuji.sakura.domain.test.bananaProductDataModel
import com.mtfuji.sakura.domain.test.seaSaltStrollerProductDataModel
import com.mtfuji.sakura.domain.discounts.BundleDiscount
import com.mtfuji.sakura.domain.discounts.BuyTwoGetOneFreeDiscount
import com.mtfuji.sakura.domain.discounts.PercentageOffCartDiscount
import com.mtfuji.sakura.domain.discounts.SpecificProductDiscount

val bundleDiscount = BundleDiscount(
    productIds = listOf(
        bananaProductDataModel.id,
        seaSaltStrollerProductDataModel.id,
        baconLettuceTomatoProductDataModel.id
    ),
    bundlePrice = 3.0,
    rating = 3,
    name = "Meal Bundle Discount"
)

val buyTwoGetOneFreeDiscount = BuyTwoGetOneFreeDiscount(
    productId = appleProductDataModel.id,
    rating = 2,
    name = "Buy 2 get 1 free Discount"
)

val percentageOffCartDiscount = PercentageOffCartDiscount(
    percentage = 25.0,
    rating = 0,
    name = "Cart Discount"
)

val specificProductDiscount = SpecificProductDiscount(
    productId = seaSaltStrollerProductDataModel.id,
    discountPercentage = 40.0,
    rating = 1,
    name = "Specific Product Discount"
)
