package com.example.latihan_navigationwitharguments.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    onNavigateToDetails: (String, Int) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }

    val mcdRed = Color(0xFFDA291C)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Your Order Details",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = mcdRed
        )

        Spacer(modifier = Modifier.height(32.dp))

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Product Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = quantity,
            onValueChange = { quantity = it },
            label = { Text("Quantity") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {
                    name = ""
                    quantity = ""
                },
                colors = ButtonDefaults.buttonColors(containerColor = mcdRed)
            ) {
                Text("Clear")
            }

            Button(
                onClick = {
                    if (name.isNotEmpty() && quantity.isNotEmpty()) {
                        quantity.toIntOrNull()?.let {
                            onNavigateToDetails(name, it)
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = mcdRed)
            ) {
                Text("Submit")
            }
        }
    }
}
