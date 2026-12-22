package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.domain.cart.models.CartItemModel
import com.mtfuji.sakura.data.cart.repositories.CartRepositoryImpl
import com.mtfuji.sakura.domain.test.appleProductDataModel
import com.mtfuji.sakura.domain.test.bananaProductDataModel
import com.mtfuji.sakura.domain.cart.usecases.GetCartItemsUseCaseImpl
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
class GetCartItemsUseCaseImplTest {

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
    private lateinit var useCase: GetCartItemsUseCaseImpl

    @BeforeEach
    fun setUp() {
        repository = CartRepositoryImpl(dispatcherProvider)
        useCase = GetCartItemsUseCaseImpl(
            dispatcherProvider = dispatcherProvider,
            cartRepository = repository
        )
    }

    @Test
    fun `when a new product is added to the cart then a new cart item is added with the appropriate information`() =
        runTest(testDispatcher) {
            repository.addProduct(appleProductDataModel, 1)
            repository.addProduct(bananaProductDataModel, 1)

            val cartList = useCase.execute()
            advanceUntilIdle()

            assertTrue(cartList.isNotEmpty())
            assertEquals(CartItemModel(appleProductDataModel, 1), cartList[0])
            assertEquals(CartItemModel(bananaProductDataModel, 1), cartList[1])
        }

    @Test
    fun `when removing a product from the cart then the product is removed`() =
        runTest(testDispatcher) {
            repository.addProduct(appleProductDataModel, 3)
            repository.addProduct(bananaProductDataModel, 1)

            val cartList = useCase.execute()
            advanceUntilIdle()
            assertTrue(cartList.isNotEmpty())
            assertEquals(CartItemModel(appleProductDataModel, 3), cartList[0])
            assertEquals(CartItemModel(bananaProductDataModel, 1), cartList[1])

            repository.removeProduct(appleProductDataModel)
            repository.removeProduct(bananaProductDataModel)

            val cartList2 = useCase.execute()
            advanceUntilIdle()

            assertTrue(cartList2.isEmpty())
        }
}
