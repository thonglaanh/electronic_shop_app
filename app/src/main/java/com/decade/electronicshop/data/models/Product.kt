package com.decade.electronicshop.data.models

data class Product(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val price: Long = 0,
    val imageUrl: String = "",
    val category: String = "",
    val brand: String = "",
    val stock: Int = 0,
    val rating: Float = 0f,
    val ratingCount: Int = 0,
    val specifications: Map<String, String> = emptyMap(),
    val createdAt: Long = System.currentTimeMillis()
)
