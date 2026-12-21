package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.data.shop.models.ProductDataModel
import com.mtfuji.sakura.data.cart.repositories.CartRepository
import com.mtfuji.sakura.utilities.DispatcherProvider
import kotlinx.coroutines.withContext

class RemoveProductFromCartUseCaseImpl(
    private val dispatcherProvider: DispatcherProvider,
    private val cartRepository: CartRepository
): RemoveProductFromCartUseCase {
    override suspend fun execute(productDataModel: ProductDataModel) {
        withContext(dispatcherProvider.io) {
            cartRepository.removeProduct(productDataModel)
        }
    }
}
