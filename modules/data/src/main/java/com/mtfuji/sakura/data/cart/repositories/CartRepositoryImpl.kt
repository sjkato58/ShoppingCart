package com.mtfuji.sakura.data.cart.repositories

import com.mtfuji.sakura.data.cart.models.CartItemModel
import com.mtfuji.sakura.data.shop.models.ProductDataModel
import com.mtfuji.sakura.utilities.DispatcherProvider
import kotlinx.coroutines.withContext

class CartRepositoryImpl(
    private val dispatcherProvider: DispatcherProvider
): CartRepository {
    private val items: MutableList<CartItemModel> = mutableListOf()

    override suspend fun addProduct(productDataModel: ProductDataModel, quantity: Int) {
        withContext(dispatcherProvider.io) {
            val existingItem = items.find { it.product.id == productDataModel.id }
            if (existingItem != null) {
                existingItem.quantity += quantity
            } else {
                items.add(CartItemModel(productDataModel, quantity))
            }
        }
    }

    override suspend fun removeProduct(productDataModel: ProductDataModel) {
        withContext(dispatcherProvider.io) {
            items.removeIf { it.product.id == productDataModel.id }
        }
    }

    override suspend fun reduceProductQuantity(productDataModel: ProductDataModel, quantity: Int) {
        withContext(dispatcherProvider.io) {
            val existingItem = items.find { it.product.id == productDataModel.id }
            if (existingItem != null) {
                if (existingItem.quantity == 1 || existingItem.quantity < quantity) {
                    items.removeIf { it.product.id == productDataModel.id }
                } else {
                    existingItem.quantity -= quantity
                }
            }
        }
    }

    override suspend fun getTotalCost(): Double = withContext(dispatcherProvider.io) {
        items.sumOf { it.product.price * it.quantity }
    }

    override suspend fun getItems(): List<CartItemModel> = withContext(dispatcherProvider.io) {
        items
    }
}
