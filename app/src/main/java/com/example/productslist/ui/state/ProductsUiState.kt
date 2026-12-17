package com.example.productslist.ui.state

import com.example.productslist.data.model.Product

sealed interface ProductsUiState {
    data object Loading : ProductsUiState
    data class Error(val message: String) : ProductsUiState
    data class Success(val products: List<Product>) : ProductsUiState
}
