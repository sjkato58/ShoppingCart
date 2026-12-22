package com.mtfuji.sakura.domain.discounts

import com.mtfuji.sakura.domain.cart.models.CartItemModel
import com.mtfuji.sakura.domain.discounts.models.AppliedDiscountModel

private const val FREE_ITEM_DIVIDER = 3
class BuyTwoGetOneFreeDiscount(
    private val productId: String,
    override val rating: Int,
    override val name: String
): Discounts {

    override fun applyDiscount(
        appliedDiscounts: List<AppliedDiscountModel>,
        cartItemList: List<CartItemModel>
    ): AppliedDiscountModel? {
        val discountedProductIds = appliedDiscounts.obtainProductIds()
        for (cartItem in cartItemList) {
            if (discountedProductIds.contains(cartItem.product.id).not()
                && cartItem.product.id == productId) {
                val freeItems = cartItem.quantity / FREE_ITEM_DIVIDER
                return AppliedDiscountModel(
                    productIds = listOf(cartItem.product.id),
                    discountName = name,
                    discountAmount = freeItems * cartItem.product.price,
                    discountPercentage = -1.0
                )
            }
        }
        return null
    }
}
