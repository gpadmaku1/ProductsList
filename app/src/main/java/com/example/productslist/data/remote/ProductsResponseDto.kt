package com.example.productslist.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class ProductsResponseDto(val products: List<ProductDto>)
