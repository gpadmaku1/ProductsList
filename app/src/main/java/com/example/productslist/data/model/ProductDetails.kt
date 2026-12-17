package com.example.productslist.data.model

import java.math.BigDecimal

data class ProductDetails(
    val id: Int,
    val title: String,
    val description: String,
    val price: BigDecimal,
    val thumbnail: String,
    val shippingInformation: String,
)
