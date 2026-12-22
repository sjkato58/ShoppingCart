package com.mtfuji.sakura.domain.discounts

import com.mtfuji.sakura.data.cart.repositories.CartRepositoryImpl
import com.mtfuji.sakura.domain.shop.models.ProductModel
import com.mtfuji.sakura.domain.test.appleProductDataModel
import com.mtfuji.sakura.domain.test.baconLettuceTomatoProductDataModel
import com.mtfuji.sakura.domain.test.bananaProductDataModel
import com.mtfuji.sakura.domain.test.carrotProductDataModel
import com.mtfuji.sakura.domain.test.seaSaltStrollerProductDataModel
import com.mtfuji.sakura.domain.discounts.models.AppliedDiscountModel
import com.mtfuji.sakura.domain.dummyDiscounts.bundleDiscount
import com.mtfuji.sakura.domain.dummyDiscounts.buyTwoGetOneFreeDiscount
import com.mtfuji.sakura.domain.dummyDiscounts.percentageOffCartDiscount
import com.mtfuji.sakura.domain.dummyDiscounts.specificProductDiscount
import com.mtfuji.sakura.utilities.DispatcherProvider
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DiscountManagerImplTest {

    private val testDispatcher = StandardTestDispatcher()

    private val dispatcherProvider = object : DispatcherProvider {
        override val main: CoroutineDispatcher
            get() = testDispatcher
        override val io: CoroutineDispatcher
            get() = testDispatcher
        override val default: CoroutineDispatcher
            get() = testDispatcher
        override val unconfined: CoroutineDispatcher
            get() = testDispatcher
    }

    private lateinit var repository: CartRepositoryImpl

    private lateinit var discountManager: DiscountManagerImpl

    @BeforeEach
    fun setUp() {
        repository = CartRepositoryImpl(dispatcherProvider)
    }

    @Test
    fun `when applying a cart total discount then the cart should apply that discount`() =
        runTest(dispatcherProvider.io) {
            populateCartRepository(
                listOf(
                    Pair(appleProductDataModel, 1),
                    Pair(bananaProductDataModel, 1),
                    Pair(carrotProductDataModel, 4)
                )
            )
            initDiscountManager(
                listOf(percentageOffCartDiscount)
            )
            val result = discountManager.calculateTotalDiscount()
            advanceUntilIdle()
            println("result: $result")

            val expected = AppliedDiscountModel(
                listOf("Cart"),
                percentageOffCartDiscount.name,
                -1.0,
                discountPercentage = 25.0
            )
            assertEquals(2.25, result.finalTotal)
            assertEquals(0.75, result.totalDiscount)
            assertTrue(result.appliedDiscounts.isNotEmpty())
            assertEquals(expected, result.appliedDiscounts[0])
        }

    @Test
    fun `when applying a buy 2 get 1 free discount then the cart should apply that discount`() =
        runTest(dispatcherProvider.io) {
            populateCartRepository(
                listOf(
                    Pair(appleProductDataModel, 5),
                    Pair(bananaProductDataModel, 1)
                )
            )
            initDiscountManager(
                listOf(buyTwoGetOneFreeDiscount)
            )
            val result = discountManager.calculateTotalDiscount()
            advanceUntilIdle()
            println("result: $result")

            val expected = AppliedDiscountModel(
                listOf(appleProductDataModel.id),
                buyTwoGetOneFreeDiscount.name,
                0.75,
                -1.0
            )
            assertEquals(4.25, result.finalTotal)
            assertEquals(0.75, result.totalDiscount)
            assertTrue(result.appliedDiscounts.isNotEmpty())
            assertEquals(expected, result.appliedDiscounts[0])
        }

    @Test
    fun `when applying a specific product discount then the cart should apply that discount`() =
        runTest(dispatcherProvider.io) {
            populateCartRepository(
                listOf(
                    Pair(seaSaltStrollerProductDataModel, 4),
                    Pair(appleProductDataModel, 2)
                )
            )
            initDiscountManager(
                listOf(specificProductDiscount)
            )
            val result = discountManager.calculateTotalDiscount()
            advanceUntilIdle()
            println("result: $result")

            val expected = AppliedDiscountModel(
                listOf(seaSaltStrollerProductDataModel.id),
                specificProductDiscount.name,
                1.6,
                -1.0
            )
            assertEquals(3.9, result.finalTotal)
            assertEquals(1.6, result.totalDiscount)
            assertTrue(result.appliedDiscounts.isNotEmpty())
            assertEquals(expected, result.appliedDiscounts[0])
        }

    @Test
    fun `when applying a bundle discount then the cart should apply that discount`() =
        runTest(dispatcherProvider.io) {
            populateCartRepository(
                listOf(
                    Pair(seaSaltStrollerProductDataModel, 3),
                    Pair(baconLettuceTomatoProductDataModel, 2),
                    Pair(bananaProductDataModel, 3)
                )
            )
            initDiscountManager(
                listOf(bundleDiscount)
            )
            val result = discountManager.calculateTotalDiscount()
            advanceUntilIdle()
            println("result: $result")

            val expected = AppliedDiscountModel(
                listOf(
                    bananaProductDataModel.id,
                    seaSaltStrollerProductDataModel.id,
                    baconLettuceTomatoProductDataModel.id
                ),
                bundleDiscount.name,
                3.5,
                -1.0
            )
            assertEquals(8.25, result.finalTotal)
            assertEquals(3.5, result.totalDiscount)
            assertTrue(result.appliedDiscounts.isNotEmpty())
            assertEquals(expected, result.appliedDiscounts[0])
        }

    @Test
    fun `when applying multiple discounts then the cart should apply those that apply appropriately`() =
        runTest(dispatcherProvider.io) {
            populateCartRepository(
                listOf(
                    Pair(appleProductDataModel, 5),
                    Pair(seaSaltStrollerProductDataModel, 1),
                    Pair(bananaProductDataModel, 3),
                    Pair(baconLettuceTomatoProductDataModel, 1)
                )
            )
            initDiscountManager(
                listOf(buyTwoGetOneFreeDiscount, bundleDiscount)
            )
            val result = discountManager.calculateTotalDiscount()
            advanceUntilIdle()
            println("result: $result")

            val expected = AppliedDiscountModel(
                listOf(
                    bananaProductDataModel.id,
                    seaSaltStrollerProductDataModel.id,
                    baconLettuceTomatoProductDataModel.id
                ),
                bundleDiscount.name,
                1.75,
                -1.0
            )
            val expected2 = AppliedDiscountModel(
                listOf(appleProductDataModel.id),
                buyTwoGetOneFreeDiscount.name,
                0.75,
                -1.0
            )
            assertEquals(8.5, result.finalTotal)
            assertEquals(2.5, result.totalDiscount)
            assertTrue(result.appliedDiscounts.isNotEmpty())
            assertEquals(expected, result.appliedDiscounts[0])
            assertEquals(expected2, result.appliedDiscounts[1])
        }

    @Test
    fun `when applying multiple discounts and one is to be ignored then the cart should apply those that apply appropriately`() =
        runTest(dispatcherProvider.io) {
            populateCartRepository(
                listOf(
                    Pair(appleProductDataModel, 5),
                    Pair(seaSaltStrollerProductDataModel, 2),
                    Pair(bananaProductDataModel, 3),
                    Pair(baconLettuceTomatoProductDataModel, 1)
                )
            )
            initDiscountManager(
                listOf(
                    buyTwoGetOneFreeDiscount,
                    bundleDiscount,
                    specificProductDiscount,
                    percentageOffCartDiscount
                )
            )
            val result = discountManager.calculateTotalDiscount()
            advanceUntilIdle()
            println("result: $result")

            val expected = AppliedDiscountModel(
                listOf(
                    bananaProductDataModel.id,
                    seaSaltStrollerProductDataModel.id,
                    baconLettuceTomatoProductDataModel.id
                ),
                bundleDiscount.name,
                1.75,
                -1.0
            )
            val expected2 = AppliedDiscountModel(
                listOf(appleProductDataModel.id),
                buyTwoGetOneFreeDiscount.name,
                0.75,
                -1.0
            )
            assertEquals(9.5, result.finalTotal)
            assertEquals(2.5, result.totalDiscount)
            assertTrue(result.appliedDiscounts.isNotEmpty())
            assertEquals(expected, result.appliedDiscounts[0])
            assertEquals(expected2, result.appliedDiscounts[1])
        }

    private suspend fun populateCartRepository(
        productsToAdd: List<Pair<ProductModel, Int>>
    ) {
        productsToAdd.forEach { pair ->
            repository.addProduct(pair.first, pair.second)
        }

    }

    private fun initDiscountManager(
        discountList: List<Discounts>
    ) {
        discountManager = DiscountManagerImpl(
            dispatcherProvider = dispatcherProvider,
            discounts = discountList,
            cartRepository = repository
        )
    }
}
