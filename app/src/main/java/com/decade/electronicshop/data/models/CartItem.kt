package com.decade.electronicshop.data.models

data class CartItem(
    val id: String = "",
    val productId: String = "",
    val quantity: Int = 1,
    val userId: String = "",
    val addedAt: Long = System.currentTimeMillis(),
    val product: Product? = null
)
