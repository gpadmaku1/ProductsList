package com.example.productslist.data.remote

import com.example.productslist.data.model.Product
import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(val id: Int, val title: String, val thumbnail: String, val price: Double)

fun ProductDto.toDomainModel(): Product = Product(
    id = id,
    title = title,
    thumbnail = thumbnail,
    price = price.toBigDecimal()
)