package com.example.drinksapplication.presentation.screens.other

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.drinksapplication.presentation.ui_components.MyBottomNavBar
import com.example.drinksapplication.presentation.viewmodel.DrinksViewModel
import com.example.drinksapplication.presentation.theme.RoyalBlue
import com.example.drinksapplication.presentation.screens.HomeScreen.ProductsGrid

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(navController: NavController, viewModel: DrinksViewModel) {
    val cartItems = viewModel.cartItems.value
    val productsInCart = viewModel.allProducts.filter { cartItems.containsKey(it.id) }
    val totalPrice = productsInCart.sumOf { it.price * (cartItems[it.id] ?: 0) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("My Cart", fontWeight = FontWeight.Bold) })
        },
        bottomBar = { MyBottomNavBar(navController) }
    ) { innerPadding ->
        if (productsInCart.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                Text("Your cart is empty", color = Color.Gray)
            }
        } else {
            Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                LazyColumn(modifier = Modifier.weight(1f).padding(horizontal = 16.dp)) {
                    items(productsInCart) { product ->
                        val quantity = cartItems[product.id] ?: 0
                        CartItemRow(product, quantity, onAdd = { viewModel.addToCart(product.id) }, onRemove = { viewModel.removeFromCart(product.id) })
                    }
                }
                
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shadowElevation = 8.dp,
                    color = Color.White
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Total", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text("₹$totalPrice", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = RoyalBlue)
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { },
                            modifier = Modifier.fillMaxWidth().height(50.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalBlue)
                        ) {
                            Text("Checkout", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CartItemRow(product: com.example.drinksapplication.domain.Model.Product, quantity: Int, onAdd: () -> Unit, onRemove: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(product.imageRes),
            contentDescription = null,
            modifier = Modifier.size(80.dp).clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(product.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text("₹${product.price}", color = RoyalBlue, fontWeight = FontWeight.SemiBold)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onRemove) { Icon(Icons.Default.Remove, contentDescription = null, tint = RoyalBlue) }
            Text("$quantity", fontWeight = FontWeight.Bold)
            IconButton(onClick = onAdd) { Icon(Icons.Default.Add, contentDescription = null, tint = RoyalBlue) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(navController: NavController, viewModel: DrinksViewModel) {
    val favoriteIds = viewModel.favorites.value
    val favoriteProducts = viewModel.allProducts.filter { favoriteIds.contains(it.id) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Favorites", fontWeight = FontWeight.Bold) })
        },
        bottomBar = { MyBottomNavBar(navController) }
    ) { innerPadding ->
        if (favoriteProducts.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                Text("No favorites yet", color = Color.Gray)
            }
        } else {
            ProductsGrid(
                products = favoriteProducts,
                modifier = Modifier.padding(innerPadding),
                onProductClick = { productId -> navController.navigate("detail/$productId") },
                favorites = favoriteIds,
                onFavoriteClick = { viewModel.toggleFavorite(it) }
            ) {
                // Empty top content
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Profile", fontWeight = FontWeight.Bold) })
        },
        bottomBar = { MyBottomNavBar(navController) }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Surface(modifier = Modifier.size(120.dp), shape = CircleShape, color = RoyalBlue.copy(alpha = 0.1f)) {
                Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.padding(20.dp).size(80.dp), tint = RoyalBlue)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("John Doe", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("john.doe@example.com", color = Color.Gray)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            ProfileMenuItem(Icons.Default.Settings, "Settings")
            ProfileMenuItem(Icons.Default.History, "Order History")
            ProfileMenuItem(Icons.Default.Help, "Help & Support")
            ProfileMenuItem(Icons.Default.Logout, "Logout", textColor = Color.Red)
        }
    }
}

@Composable
fun ProfileMenuItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, textColor: Color = Color.Black) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = if (textColor == Color.Red) Color.Red else RoyalBlue)
        Spacer(modifier = Modifier.width(16.dp))
        Text(title, modifier = Modifier.weight(1f), fontSize = 16.sp, color = textColor)
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray)
    }
}
