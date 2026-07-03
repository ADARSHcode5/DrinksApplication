package com.example.drinksapplication.presentation.screens.HomeScreen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.drinksapplication.domain.Model.Product

@Composable
fun ProductsGrid(
    products: List<Product>,
    modifier: Modifier = Modifier,
    onProductClick: (Int) -> Unit = {},
    favorites: Set<Int> = emptySet(),
    onFavoriteClick: (Int) -> Unit = {},
    onAddToCart: (Int) -> Unit = {},
    topContent: @Composable () -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(all = 8.dp)
    ) {
        item {
            topContent()
        }

        items(products.chunked(size = 2)) { rowItems ->
            Row(modifier = Modifier.fillMaxWidth()) {
                for (product in rowItems) {
                    ProductCard(
                        product = product,
                        modifier = Modifier.weight(1f),
                        isFavorite = favorites.contains(product.id),
                        onFavoriteClick = { onFavoriteClick(product.id) },
                        onAddToCart = { onAddToCart(product.id) },
                        onClick = { onProductClick(product.id) }
                    )
                }
                if (rowItems.size < 2) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
