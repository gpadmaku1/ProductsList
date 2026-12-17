package com.example.productslist.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productslist.data.repository.ProductRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductDetailViewModel(
    private val productId: Int,
    private val repository: ProductRepository
): ViewModel() {
    private val _productDetailUiState: MutableStateFlow<ProductDetailUiState> =
        MutableStateFlow(ProductDetailUiState.Loading)
    val productDetailUiState = _productDetailUiState.asStateFlow()
    private var loadJob: Job? = null

    init {
        loadProductDetails()
    }

    private fun loadProductDetails() {
        loadJob?.cancel()
        _productDetailUiState.value = ProductDetailUiState.Loading
        loadJob = viewModelScope.launch {
            try {
                _productDetailUiState.value = ProductDetailUiState.Success(
                    repository.getProductDetails(productId)
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                e.printStackTrace()
                _productDetailUiState.value = ProductDetailUiState.Error(
                    "Product detail loading failed."
                )
            }
        }
    }

    fun retry() {
        loadProductDetails()
    }
}