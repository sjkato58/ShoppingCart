package com.mtfuji.sakura.data.repositories

import com.mtfuji.sakura.data.cart.repositories.CartRepositoryImpl
import com.mtfuji.sakura.domain.test.appleProductDataModel
import com.mtfuji.sakura.domain.test.bananaProductDataModel
import com.mtfuji.sakura.domain.cart.models.CartItemModel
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
class CartRepositoryImplTest {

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

    @BeforeEach
    fun setUp() {
        repository = CartRepositoryImpl(dispatcherProvider)
    }

    @Test
    fun `when a new product is added to the cart then a new cart item is added with the appropriate information`() =
        runTest(testDispatcher) {
            repository.addProduct(appleProductDataModel, 1)
            repository.addProduct(bananaProductDataModel, 1)

            val cartList = repository.getItems()
            advanceUntilIdle()

            assertTrue(cartList.isNotEmpty())
            assertEquals(CartItemModel(appleProductDataModel, 1), cartList[0])
            assertEquals(CartItemModel(bananaProductDataModel, 1), cartList[1])
        }

    @Test
    fun `when adding to a product to the cart that already exists then the quantity should increase`() =
        runTest(testDispatcher) {
            repository.addProduct(appleProductDataModel, 1)
            repository.addProduct(bananaProductDataModel, 1)

            val cartList = repository.getItems()
            advanceUntilIdle()
            assertTrue(cartList.isNotEmpty())
            assertEquals(CartItemModel(appleProductDataModel, 1), cartList[0])
            assertEquals(CartItemModel(bananaProductDataModel, 1), cartList[1])

            repository.addProduct(appleProductDataModel, 2)

            val cartList2 = repository.getItems()
            advanceUntilIdle()

            assertTrue(cartList2.isNotEmpty())
            assertEquals(CartItemModel(appleProductDataModel, 3), cartList2[0])
            assertEquals(CartItemModel(bananaProductDataModel, 1), cartList2[1])
        }

    @Test
    fun `when removing a product from the cart then the product is removed`() =
        runTest(testDispatcher) {
            repository.addProduct(appleProductDataModel, 3)
            repository.addProduct(bananaProductDataModel, 1)

            val cartList = repository.getItems()
            advanceUntilIdle()
            assertTrue(cartList.isNotEmpty())
            assertEquals(CartItemModel(appleProductDataModel, 3), cartList[0])
            assertEquals(CartItemModel(bananaProductDataModel, 1), cartList[1])

            repository.removeProduct(appleProductDataModel)
            repository.removeProduct(bananaProductDataModel)

            val cartList2 = repository.getItems()
            advanceUntilIdle()

            assertTrue(cartList2.isEmpty())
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

            repository.reduceProductQuantity(appleProductDataModel)
            repository.reduceProductQuantity(bananaProductDataModel)

            val cartList2 = repository.getItems()
            advanceUntilIdle()

            assertTrue(cartList2.isNotEmpty())
            assertEquals(CartItemModel(appleProductDataModel, 2), cartList2[0])
        }

    @Test
    fun `when requesting the total price in the shopping cart then all products are added together appropriately`() =
        runTest(testDispatcher) {
            repository.addProduct(appleProductDataModel, 3)
            repository.addProduct(bananaProductDataModel, 1)

            val cartList = repository.getItems()
            advanceUntilIdle()
            assertTrue(cartList.isNotEmpty())
            assertEquals(CartItemModel(appleProductDataModel, 3), cartList[0])
            assertEquals(CartItemModel(bananaProductDataModel, 1), cartList[1])
            val totalPrice = repository.getTotalCost()
            val expected = (appleProductDataModel.price * 3) + (bananaProductDataModel.price)
            assertEquals(expected, totalPrice, DOUBLE_DELTA)
        }

    companion object {
        const val DOUBLE_DELTA = 1e-15
    }
}
