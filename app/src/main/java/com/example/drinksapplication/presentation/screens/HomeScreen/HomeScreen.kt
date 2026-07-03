package com.example.drinksapplication.presentation.screens.HomeScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.drinksapplication.R
import com.example.drinksapplication.presentation.ui_components.MyBottomNavBar
import com.example.drinksapplication.presentation.viewmodel.DrinksViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: DrinksViewModel,
    onProductClick: (Int) -> Unit = {}
) {
    val location = "New York"
    var selectedCategory by remember { mutableStateOf("All Drinks") }
    val searchQuery by viewModel.searchQuery
    
    val favorites = viewModel.favorites.value
    val allProducts = viewModel.allProducts

    val filteredProducts = allProducts.filter { product ->
        val matchesCategory = if (selectedCategory == "All Drinks") true else product.category == selectedCategory
        val matchesSearch = product.name.contains(searchQuery, ignoreCase = true)
        matchesCategory && matchesSearch
    }

    Scaffold(
        bottomBar = { MyBottomNavBar(navController) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxWidth().fillMaxHeight(fraction = 1f / 3f)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF000000),
                            Color(0xFF0D47A1),
                            Color(0xFF2196F3)
                        )
                    )
                )
        )

        ProductsGrid(
            products = filteredProducts,
            modifier = Modifier.padding(innerPadding),
            onProductClick = onProductClick,
            favorites = favorites,
            onFavoriteClick = { id -> viewModel.toggleFavorite(id) },
            onAddToCart = { id -> viewModel.addToCart(id) }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(text = "Location", color = Color.Gray, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = location, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    Icon(imageVector = Icons.Default.KeyboardArrowDown, contentDescription = null, tint = Color.White)
                }
                Spacer(modifier = Modifier.height(30.dp))
                
                MySearchBar(
                    query = searchQuery,
                    onQueryChange = { viewModel.onSearchQueryChange(it) }
                )

                Spacer(modifier = Modifier.height(40.dp))
                Image(
                    painter = painterResource(id = R.drawable.promo),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().height(180.dp).clip(RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(16.dp))
                HomeScreenCategories(
                    selectedCategory = selectedCategory,
                    onCategorySelected = { selectedCategory = it }
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
