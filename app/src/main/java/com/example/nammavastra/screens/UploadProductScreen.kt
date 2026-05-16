package com.example.nammavastra.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.nammavastra.models.ProductItem
import com.example.nammavastra.models.ProductRepository

@Composable
fun UploadProductScreen() {

    var productName by remember { mutableStateOf("") }
    var productPrice by remember { mutableStateOf("") }
    var productDescription by remember { mutableStateOf("") }

    var imageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    val launcher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri ->

            imageUri = uri
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Upload Product 📦",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                launcher.launch("image/*")
            }
        ) {

            Text("Select Product Image")
        }

        Spacer(modifier = Modifier.height(20.dp))

        imageUri?.let {

            AsyncImage(
                model = it,
                contentDescription = null,
                modifier = Modifier
                    .size(220.dp)
                    .clip(RoundedCornerShape(20.dp)),

                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = productName,
            onValueChange = {
                productName = it
            },
            label = {
                Text("Product Name")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = productPrice,
            onValueChange = {
                productPrice = it
            },
            label = {
                Text("Product Price")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = productDescription,
            onValueChange = {
                productDescription = it
            },
            label = {
                Text("Product Description")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                if (
                    productName.isNotEmpty() &&
                    productPrice.isNotEmpty() &&
                    imageUri != null
                ) {

                    ProductRepository.productList.add(

                        ProductItem(
                            name = productName,
                            price = "₹$productPrice",
                            image = imageUri.toString()
                        )
                    )

                    productName = ""
                    productPrice = ""
                    productDescription = ""
                    imageUri = null
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Upload Product")
        }
    }
}