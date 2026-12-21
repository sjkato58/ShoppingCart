package com.mtfuji.sakura.domain.shop.usecases

import com.mtfuji.sakura.data.shop.repositories.ShoppingItemsRepository
import com.mtfuji.sakura.domain.shop.mappers.toModel
import com.mtfuji.sakura.domain.shop.models.ProductModel
import com.mtfuji.sakura.utilities.DispatcherProvider
import com.mtfuji.sakura.utilities.Outcome
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

@Suppress("TooGenericExceptionCaught")// TODO handle specific exceptions
class GetProductListUseCaseImpl(
    private val dispatcherProvider: DispatcherProvider,
    private val repository: ShoppingItemsRepository
): GetProductListUseCase {
    override fun getProducts(): Flow<Outcome<List<ProductModel>>> = flow {
        try {
            emit(Outcome.Success(repository.getProducts().toModel()))
        } catch (ex: Exception) {
            emit(Outcome.Error(ex))
        }
    }.flowOn(dispatcherProvider.io)
}
