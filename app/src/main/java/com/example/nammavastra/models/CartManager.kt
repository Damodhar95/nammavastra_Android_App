package com.example.nammavastra.models

import androidx.compose.runtime.mutableStateListOf

object CartManager {

    val cartItems = mutableStateListOf<ProductItem>()

    fun addToCart(product: ProductItem) {

        cartItems.add(product)
    }
}

data class ProductItem(

    val name: String,
    val price: String,
    val image: String
)