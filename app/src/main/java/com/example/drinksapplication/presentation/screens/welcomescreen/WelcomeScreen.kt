package com.example.drinksapplication.presentation.screens.welcomescreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.drinksapplication.R
import com.example.drinksapplication.presentation.theme.ForestGreen
import com.example.drinksapplication.presentation.theme.MintCream
import com.example.drinksapplication.presentation.theme.RoyalBlue
import com.example.drinksapplication.presentation.theme.SlateGray
import com.example.drinksapplication.presentation.theme.SunsetOrange

@Preview(showBackground = true)
@Composable
fun WelcomeScreen(onExploreClick: () -> Unit = {}){

    Box(
        modifier = Modifier.fillMaxSize()
    ){
        Image(
            painter=painterResource(id= R.drawable.welcomescreen),
            contentDescription = "Welcome Image",
            modifier= Modifier.fillMaxSize(),
            contentScale= ContentScale.Crop

        )

        Column(
            modifier = Modifier.fillMaxSize().padding(vertical = 70.dp, horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
        ) {
            Text(
                text = "REFRESHMENT AT YOUR FINGER TIPS",
                color = Color.White,
                style = MaterialTheme.typography.displaySmall.copy(
                    shadow = Shadow(
                        color = Color.Black,
                        offset = Offset(4f, 4f),
                        blurRadius = 8f
                    )
                ),
                fontWeight = FontWeight.Bold,
                fontSize = 36.sp,
                textAlign = TextAlign.Center,
                lineHeight = 44.sp
            )

            Spacer(modifier = Modifier.height(height = 16.dp))

            Text(
                text = "Quench your thirst with instant access to refreshing drinks, anytime and anywhere...",
                color = Color.White,
                textAlign = TextAlign.Center,
                fontSize = 15.sp

            )

            Spacer(modifier = Modifier.height(height = 50.dp))

            Button(
                onClick = onExploreClick,
                modifier = Modifier.fillMaxWidth().height(height = 50.dp) ,
                shape = RoundedCornerShape(size = 10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = RoyalBlue,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Get Started",
                    fontSize = 18.sp
                )
            }
        }
    }
}
