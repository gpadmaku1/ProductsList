package com.example.productslist.data.remote

import com.example.productslist.data.model.ProductDetails
import kotlinx.serialization.Serializable

@Serializable
data class ProductDetailDto(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val thumbnail: String,
    val shippingInformation: String,
)

fun ProductDetailDto.toDomainModel() : ProductDetails = ProductDetails(
    id = id,
    title = title,
    description = description,
    price = price.toBigDecimal(),
    thumbnail = thumbnail,
    shippingInformation = shippingInformation
)
