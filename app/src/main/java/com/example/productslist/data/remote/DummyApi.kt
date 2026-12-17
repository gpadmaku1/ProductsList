package com.example.productslist.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface DummyApi {
    @GET("products")
    suspend fun getProducts(
        @Query("limit") limit: Int,
        @Query("select") select: String
    ) : ProductsResponseDto

    @GET("products/{id}")
    suspend fun getProductDetails(
        @Path("id") productId: Int
    ) : ProductDetailDto
}