package com.example.productslist.ui.composables

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.productslist.data.remote.Network
import com.example.productslist.data.repository.ProductRepositoryImpl
import com.example.productslist.ui.state.ProductsViewModel

@Composable
fun ProductListScreen(
    onProductClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val productsViewModel = viewModel { ProductsViewModel(ProductRepositoryImpl(Network.api)) }
    val productUiState by productsViewModel.productsUiState.collectAsStateWithLifecycle()
    ProductListContent(
        state = productUiState,
        onRetry = productsViewModel::retry,
        onProductClick = onProductClick,
        modifier = modifier
    )
}