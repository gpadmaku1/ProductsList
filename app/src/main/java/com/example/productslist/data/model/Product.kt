package com.example.productslist.data.model

import java.math.BigDecimal

data class Product(
    val id: Int,
    val title: String,
    val thumbnail: String,
    val price: BigDecimal
)
