package com.example.drinksapplication.presentation.screens.HomeScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.drinksapplication.domain.Model.Product
import com.example.drinksapplication.presentation.theme.IceBlue
import com.example.drinksapplication.presentation.theme.NavyBlue

@Composable
fun ProductCard(
    product: Product,
    modifier: Modifier = Modifier,
    isFavorite: Boolean = false,
    onFavoriteClick: () -> Unit = {},
    onAddToCart: () -> Unit = {},
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(all = 4.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(size = 16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(all = 6.dp)) {
            Box(modifier = Modifier.fillMaxWidth().height(height = 120.dp)) {
                Image(
                    painter = painterResource(id = product.imageRes),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize().clip(shape = RoundedCornerShape(size = 16.dp))
                )
                Box(
                    modifier = Modifier.align(Alignment.TopEnd)
                        .padding(all = 4.dp)
                        .background(color = Color.White.copy(alpha = 0.7f), shape = RoundedCornerShape(size = 8.dp))
                        .clickable { onFavoriteClick() }
                        .padding(all = 4.dp)
                ){
                    Icon(
                        imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = null,
                        tint = if (isFavorite) Color.Red else IceBlue,
                        modifier = Modifier.size(size = 20.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(height = 6.dp))
            Text(
                text = product.name,
                style = MaterialTheme.typography.titleSmall.copy(color = Color.Black, fontWeight = FontWeight.SemiBold),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(height = 2.dp))
            Text(
                text = product.description,
                style = MaterialTheme.typography.labelSmall.copy(color = Color.Gray),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(height = 8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "₹${product.price}",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold, color = Color.Black)
                )
                IconButton(
                    onClick = onAddToCart,
                    modifier = Modifier.background(color = NavyBlue, shape = RoundedCornerShape(size = 8.dp)).size(32.dp)
                ) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}
