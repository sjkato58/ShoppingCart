package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.domain.discounts.DiscountManagerImpl
import com.mtfuji.sakura.domain.dummyDiscounts.bundleDiscount
import com.mtfuji.sakura.domain.dummyDiscounts.buyTwoGetOneFreeDiscount
import com.mtfuji.sakura.domain.dummyDiscounts.percentageOffCartDiscount
import com.mtfuji.sakura.domain.dummyDiscounts.specificProductDiscount
import com.mtfuji.sakura.data.cart.repositories.CartRepositoryImpl
import com.mtfuji.sakura.domain.test.appleProductDataModel
import com.mtfuji.sakura.domain.test.baconLettuceTomatoProductDataModel
import com.mtfuji.sakura.domain.test.bananaProductDataModel
import com.mtfuji.sakura.domain.test.seaSaltStrollerProductDataModel
import com.mtfuji.sakura.domain.cart.usecases.CheckoutUseCase
import com.mtfuji.sakura.domain.cart.usecases.CheckoutUseCaseImpl
import com.mtfuji.sakura.domain.discounts.models.AppliedDiscountModel
import com.mtfuji.sakura.utilities.DispatcherProvider
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class CheckoutUseCaseImplTest {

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
    private lateinit var useCase: CheckoutUseCase

    @BeforeEach
    fun setUp() {
        repository = CartRepositoryImpl(dispatcherProvider)
        discountManager = DiscountManagerImpl(
            dispatcherProvider = dispatcherProvider,
            discounts = listOf(
                buyTwoGetOneFreeDiscount,
                bundleDiscount,
                specificProductDiscount,
                percentageOffCartDiscount
            ),
            cartRepository = repository
        )
        useCase = CheckoutUseCaseImpl(
            dispatcherProvider = dispatcherProvider,
            discountManager = discountManager
        )
    }

    @Test
    fun `when applying multiple discounts and one is to be ignored then the cart should apply those that apply appropriately`() = runTest(dispatcherProvider.io) {
        repository.addProduct(appleProductDataModel, 5)
        repository.addProduct(seaSaltStrollerProductDataModel, 2)
        repository.addProduct(bananaProductDataModel, 3)
        repository.addProduct(baconLettuceTomatoProductDataModel, 1)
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
}
