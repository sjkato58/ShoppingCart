package com.mtfuji.sakura.domain.discounts

import com.mtfuji.sakura.domain.cart.models.CartItemModel
import com.mtfuji.sakura.domain.discounts.models.AppliedDiscountModel

interface Discounts {
    val rating: Int
    val name: String
    fun applyDiscount(
        appliedDiscounts: List<AppliedDiscountModel>,
        cartItemList: List<CartItemModel>
    ): AppliedDiscountModel?
}
