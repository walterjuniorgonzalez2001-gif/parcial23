package com.example.mobileappproject

import java.io.Serializable

data class Item(
    val title: String,
    val description: String,
    val imageUrl: String
) : Serializable