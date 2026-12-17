package com.example.productslist.ui

import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale


fun formatPrice(price: BigDecimal): String =
    NumberFormat.getCurrencyInstance(Locale.US).format(price)