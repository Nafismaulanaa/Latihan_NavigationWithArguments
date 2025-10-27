package com.example.latihan_navigationwitharguments

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.latihan_navigationwitharguments.ui.theme.Home
import com.example.latihan_navigationwitharguments.ui.theme.HomeScreen
import com.example.latihan_navigationwitharguments.ui.theme.Latihan_NavigationWithArgumentsTheme
import com.example.latihan_navigationwitharguments.ui.theme.OrderDetails
import com.example.latihan_navigationwitharguments.ui.theme.OrderDetailsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Home
    ) {
        composable<Home> {
            HomeScreen(
                onNavigateToDetails = { productName, quantity ->
                    navController.navigate(OrderDetails(productName, quantity))
                }
            )
        }
        composable<OrderDetails> {
            val args = it.toRoute<OrderDetails>()
            OrderDetailsScreen(
                navController = navController,
                productName = args.productName,
                quantity = args.quantity
            )
        }
    }
}