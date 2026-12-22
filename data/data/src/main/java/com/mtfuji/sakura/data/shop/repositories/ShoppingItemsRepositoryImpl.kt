package com.mtfuji.sakura.data.shop.repositories

import com.mtfuji.sakura.data.shop.sources.local.ShopLocalDataSource
import com.mtfuji.sakura.data.shop.sources.remote.ShopRemoteDataSource
import com.mtfuji.sakura.data.shop.mappers.toDomainModel
import com.mtfuji.sakura.domain.shop.models.ProductModel
import com.mtfuji.sakura.domain.shop.repositories.ShoppingItemsRepository as DomainShoppingItemsRepository
import com.mtfuji.sakura.utilities.DispatcherProvider
import kotlinx.coroutines.withContext

class NoItemsException: Exception("No Items!")

class ShoppingItemsRepositoryImpl(
    private val dispatcherProvider: DispatcherProvider,
    private val localDataSource: ShopLocalDataSource,
    private val remoteDataSource: ShopRemoteDataSource
): DomainShoppingItemsRepository {
    override suspend fun getProducts(): List<ProductModel> {
        return withContext(dispatcherProvider.io) {
            val items = localDataSource.getShoppingData()
            if (items.isEmpty()) {
                fetchProducts()
            } else {
                items.toDomainModel()
            }
        }
    }

    override suspend fun fetchProducts(): List<ProductModel> {
        return withContext(dispatcherProvider.io) {
            val response = remoteDataSource.loadShopData()
            if (response.isNotEmpty()) {
                localDataSource.setShoppingData(response)
                response.toDomainModel()
            } else {
                throw NoItemsException()
            }
        }
    }
}
