package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.domain.cart.repositories.CartRepository
import com.mtfuji.sakura.domain.shop.models.ProductModel
import com.mtfuji.sakura.utilities.DispatcherProvider
import kotlinx.coroutines.withContext

class RemoveProductFromCartUseCaseImpl(
    private val dispatcherProvider: DispatcherProvider,
    private val cartRepository: CartRepository
): RemoveProductFromCartUseCase {
    override suspend fun execute(productModel: ProductModel) {
        withContext(dispatcherProvider.io) {
            cartRepository.removeProduct(productModel)
        }
    }
}
