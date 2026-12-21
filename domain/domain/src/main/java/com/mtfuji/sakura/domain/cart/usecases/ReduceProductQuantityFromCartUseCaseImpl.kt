package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.data.shop.models.ProductDataModel
import com.mtfuji.sakura.data.cart.repositories.CartRepository
import com.mtfuji.sakura.utilities.DispatcherProvider
import kotlinx.coroutines.withContext

class ReduceProductQuantityFromCartUseCaseImpl(
    private val dispatcherProvider: DispatcherProvider,
    private val cartRepository: CartRepository
): ReduceProductQuantityFromCartUseCase {
    override suspend fun execute(productDataModel: ProductDataModel, quantity: Int) {
        withContext(dispatcherProvider.io) {
            cartRepository.reduceProductQuantity(productDataModel, quantity)
        }
    }
}
