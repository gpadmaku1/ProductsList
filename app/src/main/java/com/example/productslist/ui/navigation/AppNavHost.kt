package com.example.productslist.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.productslist.ui.composables.ProductDetailScreen
import com.example.productslist.ui.composables.ProductListScreen

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = ProductListRoute,
        modifier = modifier
    ) {
        composable<ProductListRoute> {
            ProductListScreen(
                onProductClick = { id -> navController.navigate(ProductDetailRoute(id))},
            )
        }
        composable<ProductDetailRoute> { backstackEntry ->
            val route: ProductDetailRoute = backstackEntry.toRoute()
            ProductDetailScreen(
                productId = route.id
            )
        }
    }
}