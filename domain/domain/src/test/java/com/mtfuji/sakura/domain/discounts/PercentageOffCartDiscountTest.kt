package com.mtfuji.sakura.domain.discounts

import com.mtfuji.sakura.domain.cart.models.CartItemModel
import com.mtfuji.sakura.domain.test.appleProductDataModel
import com.mtfuji.sakura.domain.test.bananaProductDataModel
import com.mtfuji.sakura.domain.test.carrotProductDataModel
import com.mtfuji.sakura.domain.discounts.models.AppliedDiscountModel
import com.mtfuji.sakura.domain.dummyDiscounts.buyTwoGetOneFreeDiscount
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class PercentageOffCartDiscountTest {
    private val testDispatcher = StandardTestDispatcher()

    private lateinit var discount: PercentageOffCartDiscount

    private val cartList = listOf(
        CartItemModel(
            product = appleProductDataModel,
            quantity = 4
        ),
        CartItemModel(
            product = bananaProductDataModel,
            quantity = 6
        ),
        CartItemModel(
            product = carrotProductDataModel,
            quantity = 2
        )
    )

    @BeforeEach
    fun setUp() {
        discount = PercentageOffCartDiscount(
            percentage = 25.0,
            rating = 0,
            name = DISCOUNT_NAME
        )
    }

    @Test
    fun `when a cart percentage discount is valid then it should be applied`() =
        runTest(testDispatcher) {
            val result = discount.applyDiscount(listOf(), cartList)
            advanceUntilIdle()
            //println("result: $result")
            assertTrue(result != null)
            assertEquals(DISCOUNT_NAME, result!!.discountName)
            assertEquals(25.00, result.discountPercentage)
        }

    @Test
    fun `when the cart percentage discount is not usable then it should not be applied`() =
        runTest(testDispatcher) {
            val appliedDiscountModel = AppliedDiscountModel(
                productIds = listOf(appleProductDataModel.id),
                discountName = buyTwoGetOneFreeDiscount.name,
                discountAmount = 2.0,
                discountPercentage = -1.0
            )
            val result = discount.applyDiscount(listOf(appliedDiscountModel), cartList)
            advanceUntilIdle()
            //println("result: $result")
            assertTrue(result == null)
        }

    companion object {
        const val DISCOUNT_NAME = "Cart Discount"
    }
}
