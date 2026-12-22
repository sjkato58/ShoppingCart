package com.mtfuji.sakura.domain.cart.usecases

import com.mtfuji.sakura.domain.cart.repositories.CartRepository
import com.mtfuji.sakura.utilities.DispatcherProvider
import kotlinx.coroutines.withContext

class GetCartTotalCostUseCaseImpl(
    private val dispatcherProvider: DispatcherProvider,
    private val cartRepository: CartRepository
): GetCartTotalCostUseCase {
    override suspend fun execute(): Double = withContext(dispatcherProvider.io) {
        cartRepository.getTotalCost()
    }
}
