package com.example.uas_pemrogramanmobile.models

data class CartItem(
    val id: String,
    val productName: String,
    val productPrice: Int,
    val productSize: String,
    var quantity: Int
)
