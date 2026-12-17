package com.example.productslist.ui.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.productslist.data.model.Product
import com.example.productslist.ui.formatPrice

@Composable
fun ProductListItem(product: Product, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column {
            Text(text = product.title)
            Text(text = formatPrice(product.price), modifier = Modifier.padding(top = 8.dp))
        }
        AsyncImage(
            model = product.thumbnail,
            contentDescription = product.title,
            modifier = Modifier.size(96.dp)
        )
    }
}

@Preview
@Composable
fun ProductListItemPreview() {
    ProductListItem(
        product = Product(
            id = 1,
            title = "Mascara",
            thumbnail = "",
            price = 18.12.toBigDecimal()
        )
    )
}


