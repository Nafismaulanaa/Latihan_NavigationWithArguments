package com.example.latihan_navigationwitharguments.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color // Import Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun OrderDetailsScreen(
    navController: NavController,
    productName: String,
    quantity: Int
) {
    val mcdRed = Color(0xFFDA291C)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Order Details",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = mcdRed
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(text = "Product Name: $productName", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "Quantity: $quantity", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(containerColor = mcdRed) // Atur warna background tombol
        ) {
            Text("Back")
        }
    }
}
