package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.domain.cart.models.CartItemModel
import com.mtfuji.sakura.domain.cart.repositories.CartRepository
import com.mtfuji.sakura.utilities.DispatcherProvider
import kotlinx.coroutines.withContext

class GetCartItemsUseCaseImpl(
    private val dispatcherProvider: DispatcherProvider,
    private val cartRepository: CartRepository
): GetCartItemsUseCase {
    override suspend fun execute(): List<CartItemModel> = withContext(dispatcherProvider.io) {
        cartRepository.getItems()
    }
}
