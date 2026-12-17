package com.example.productslist.ui.composables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.productslist.ui.state.ProductsUiState

@Composable
fun ProductListContent(
    state: ProductsUiState,
    onProductClick: (Int) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    when (state) {
        is ProductsUiState.Error -> {
            Column(
                modifier = modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = state.message)
                Button(onClick = onRetry) {
                    Text(text = "Retry")
                }
            }
        }
        ProductsUiState.Loading -> {
            Box(
                modifier = modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator()
            }
        }
        is ProductsUiState.Success -> {
            Column(
                modifier = modifier.fillMaxSize()
            ) {
                Text(
                    text = "Products",
                    fontSize = 24.sp,
                    modifier = Modifier.padding(8.dp)
                )
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(items = state.products, key = { product -> product.id}) { product ->
                        ProductListItem(product = product, modifier = Modifier.clickable {
                            onProductClick(product.id)
                        })
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}