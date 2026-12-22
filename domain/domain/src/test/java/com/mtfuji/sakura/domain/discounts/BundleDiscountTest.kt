package com.mtfuji.sakura.domain.discounts

import com.mtfuji.sakura.domain.cart.models.CartItemModel
import com.mtfuji.sakura.domain.test.baconLettuceTomatoProductDataModel
import com.mtfuji.sakura.domain.test.bananaProductDataModel
import com.mtfuji.sakura.domain.test.seaSaltStrollerProductDataModel
import com.mtfuji.sakura.domain.discounts.models.AppliedDiscountModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class BundleDiscountTest {

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var discount: BundleDiscount

    private val cartList = listOf(
        CartItemModel(
            product = bananaProductDataModel,
            quantity = 3
        ),
        CartItemModel(
            product = baconLettuceTomatoProductDataModel,
            quantity = 3
        ),
        CartItemModel(
            product = seaSaltStrollerProductDataModel,
            quantity = 2
        )
    )

    @BeforeEach
    fun setUp() {
        discount = BundleDiscount(
            productIds = listOf(
                bananaProductDataModel.id,
                baconLettuceTomatoProductDataModel.id,
                seaSaltStrollerProductDataModel.id
            ),
            bundlePrice = 3.0,
            rating = 3,
            name = DISCOUNT_NAME
        )
    }

    @Test
    fun `when a bundle discount is valid then it should be applied`() =
        runTest(testDispatcher) {
            val result = discount.applyDiscount(listOf(),  cartList)
            advanceUntilIdle()
            //println("result: $result")
            val productIdList = listOf(
                bananaProductDataModel.id,
                baconLettuceTomatoProductDataModel.id,
                seaSaltStrollerProductDataModel.id
            )
            assertTrue(result != null)
            assertEquals(3.5, result.discountAmount)
            assertEquals(productIdList, result.productIds)
            assertEquals(DISCOUNT_NAME, result.discountName)
            assertEquals(-1.0, result.discountPercentage)
        }

    @Test
    fun `when a product has already had a discount applied then this discount should not be applied`() =
        runTest(testDispatcher) {
            val appliedDiscountModel = AppliedDiscountModel(
                productIds = listOf(bananaProductDataModel.id),
                discountName = DISCOUNT_NAME,
                discountAmount = -1.0,
                discountPercentage = -1.0
            )
            val result = discount.applyDiscount(listOf(appliedDiscountModel),  cartList)
            advanceUntilIdle()
            //println("result: $result")
            assertTrue(result == null)
        }

    companion object {
        const val DISCOUNT_NAME = "Meal Bundle Discount"
    }
}
