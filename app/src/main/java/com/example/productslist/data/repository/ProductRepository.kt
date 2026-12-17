package com.example.productslist.data.repository

import com.example.productslist.data.model.Product
import com.example.productslist.data.model.ProductDetails

interface ProductRepository {
    suspend fun getProducts(): List<Product>
    suspend fun getProductDetails(id: Int): ProductDetails
}