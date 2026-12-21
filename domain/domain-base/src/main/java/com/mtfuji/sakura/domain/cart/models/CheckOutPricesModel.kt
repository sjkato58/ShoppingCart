package com.mtfuji.sakura.domain.cart.models

import com.mtfuji.sakura.domain.discounts.models.AppliedDiscountModel

data class CheckOutPricesModel(
    val finalTotal: Double,
    val totalDiscount: Double,
    val appliedDiscounts: List<AppliedDiscountModel>
)
