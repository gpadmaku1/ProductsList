package com.example.productslist.ui.state

import com.example.productslist.data.model.ProductDetails

sealed interface ProductDetailUiState {
    data object Loading : ProductDetailUiState
    data class Error(val message: String): ProductDetailUiState
    data class Success(val productDetails: ProductDetails) : ProductDetailUiState
}
