package com.example.productslist.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productslist.data.repository.ProductRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductsViewModel(private val repository: ProductRepository) : ViewModel() {
    private val _productsUiState: MutableStateFlow<ProductsUiState> = MutableStateFlow(
        ProductsUiState.Loading
    )
    val productsUiState = _productsUiState.asStateFlow()

    private var loadJob: Job? = null

    init {
        loadProducts()
    }

    private fun loadProducts() {
        loadJob?.cancel()
        _productsUiState.value = ProductsUiState.Loading
        loadJob = viewModelScope.launch {
            try {
                _productsUiState.value = ProductsUiState.Success(repository.getProducts())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                e.printStackTrace()
                _productsUiState.value = ProductsUiState.Error("Could not fetch the products.")
            }
        }
    }

    fun retry() {
        loadProducts()
    }
}