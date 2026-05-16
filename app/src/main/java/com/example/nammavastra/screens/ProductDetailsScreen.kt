package com.example.nammavastra.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.nammavastra.models.CartManager
import com.example.nammavastra.models.ProductItem

@Composable
fun ProductDetailsScreen(
    product: ProductItem
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        AsyncImage(
            model = product.image,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp),

            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = product.name,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = product.price,
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text =
                    "Premium traditional fashion product from NammaVastra marketplace."
            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    CartManager.addToCart(product)
                },
                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Add To Cart")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {

                },
                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Buy Now")
            }
        }
    }
}