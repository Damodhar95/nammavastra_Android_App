package com.example.nammavastra.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun SellerDashboardScreen( navController: NavController) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {

        item {

            Text(
                text = "Seller Dashboard 🏪",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))
        }

        item {

            DashboardCard(
                title = "Total Products",
                value = "12"
            )

            DashboardCard(
                title = "Total Orders",
                value = "48"
            )

            DashboardCard(
                title = "Total Earnings",
                value = "₹24,500"
            )
        }

        item {

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    navController.navigate("upload_product")
                },
                modifier = Modifier.fillMaxWidth()
            ) {

                Text("➕ Upload New Product")
            }

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = {

                },
                modifier = Modifier.fillMaxWidth()
            ) {

                Text("📦 Manage Products")
            }

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = {

                },
                modifier = Modifier.fillMaxWidth()
            ) {

                Text("🛒 View Orders")
            }
        }
    }
}

@Composable
fun DashboardCard(
    title: String,
    value: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),

        shape = RoundedCornerShape(20.dp)
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = title,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}