package com.example.productslist.ui.composables

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.productslist.data.remote.Network
import com.example.productslist.data.repository.ProductRepositoryImpl
import com.example.productslist.ui.state.ProductDetailViewModel

@Composable
fun ProductDetailScreen(productId: Int, modifier: Modifier = Modifier) {
    val productDetailViewModel = viewModel {
        ProductDetailViewModel(
            productId = productId, repository = ProductRepositoryImpl(
                Network.api
            )
        )
    }
    val productDetailState by productDetailViewModel.productDetailUiState.collectAsStateWithLifecycle()
    ProductDetailContent(
        productDetailState = productDetailState, onRetry = productDetailViewModel::retry, modifier = modifier
    )
}