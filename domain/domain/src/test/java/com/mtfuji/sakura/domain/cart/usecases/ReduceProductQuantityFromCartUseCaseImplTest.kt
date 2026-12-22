package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.domain.cart.models.CartItemModel
import com.mtfuji.sakura.data.cart.repositories.CartRepositoryImpl
import com.mtfuji.sakura.domain.test.appleProductDataModel
import com.mtfuji.sakura.domain.test.bananaProductDataModel
import com.mtfuji.sakura.domain.cart.usecases.ReduceProductQuantityFromCartUseCaseImpl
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
class ReduceProductQuantityFromCartUseCaseImplTest {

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
    private lateinit var useCase: ReduceProductQuantityFromCartUseCaseImpl

    @BeforeEach
    fun setUp() {
        repository = CartRepositoryImpl(dispatcherProvider)
        useCase = ReduceProductQuantityFromCartUseCaseImpl(
            dispatcherProvider = dispatcherProvider,
            cartRepository = repository
        )
    }

    @Test
    fun `when reducing a products quantity then the product quantity should be reduced appropriately`() =
        runTest(testDispatcher) {
            repository.addProduct(appleProductDataModel, 3)
            repository.addProduct(bananaProductDataModel, 1)

            val cartList = repository.getItems()
            advanceUntilIdle()
            assertTrue(cartList.isNotEmpty())
            assertEquals(CartItemModel(appleProductDataModel, 3), cartList[0])
            assertEquals(CartItemModel(bananaProductDataModel, 1), cartList[1])

            useCase.execute(appleProductDataModel)
            useCase.execute(bananaProductDataModel)

            val cartList2 = repository.getItems()
            advanceUntilIdle()

            assertTrue(cartList2.isNotEmpty())
            assertEquals(CartItemModel(appleProductDataModel, 2), cartList2[0])
        }
}
