package com.example.drinksapplication.presentation.screens.Detailscreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.drinksapplication.presentation.theme.RoyalBlue
import com.example.drinksapplication.presentation.ui_components.AppMessageDialog

@Composable
fun DetailScreenBottomBar(price: Double = 299.0, onAddToCart: () -> Unit = {}) {
    var showCartDialog by remember { mutableStateOf(false) }
    BottomAppBar(
        containerColor = Color.White,
        contentColor = Color.Black
    ) {

        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
            ) {
            Column() {
                Text(
                    text = "Price",
                    fontSize = 16.sp,
                    color = Color.Gray
                )

                Text(
                    text = "₹$price",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = RoyalBlue
                )

            }
            Spacer(modifier = Modifier.width(width = 40.dp))

            Button(
                onClick = {
                    onAddToCart()
                    showCartDialog = true
                },
                modifier = (Modifier.weight(weight = 1f))
                    .height(height = 56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = RoyalBlue,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Add to Cart",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold

                )
            }

            AppMessageDialog(
                show = showCartDialog,
                title = "Added To Cart",
                message = "Item has been added to your cart",
                onDismiss = { showCartDialog=false }
            )
        }
    }
}
