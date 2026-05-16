package com.example.nammavastra.models

import androidx.compose.runtime.mutableStateListOf

object ProductRepository {

    val productList = mutableStateListOf(

        ProductItem(
            name = "Traditional Saree",
            price = "₹1999",
            image = "https://images.unsplash.com/photo-1610030469983-98e550d6193c"
        ),

        ProductItem(
            name = "Men Kurta",
            price = "₹1499",
            image = "https://images.unsplash.com/photo-1593030761757-71fae45fa0e7"
        )
    )
}