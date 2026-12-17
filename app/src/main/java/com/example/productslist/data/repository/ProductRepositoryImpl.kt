package com.example.productslist.data.repository

import com.example.productslist.data.model.Product
import com.example.productslist.data.model.ProductDetails
import com.example.productslist.data.remote.DummyApi
import com.example.productslist.data.remote.toDomainModel

class ProductRepositoryImpl(private val api: DummyApi) : ProductRepository {
    override suspend fun getProducts(): List<Product> {
        return api.getProducts(
            limit = 20,
            select = "id,title,thumbnail,price"
        ).products.map { it.toDomainModel() }
    }

    override suspend fun getProductDetails(id: Int): ProductDetails {
        return api.getProductDetails(id).toDomainModel()
    }
}