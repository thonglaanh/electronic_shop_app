package com.decade.electronicshop.data.repository

import com.decade.electronicshop.data.models.CartItem
import com.decade.electronicshop.data.models.Product
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class CartRepository(
    private val firestore: FirebaseFirestore,
    private val productRepository: ProductRepository
) {

    suspend fun getCartItems(userId: String): Result<List<CartItem>> {
        return try {
            val snapshot = firestore.collection("cart")
                .whereEqualTo("userId", userId)
                .get()
                .await()

            val cartItems = mutableListOf<CartItem>()

            for (doc in snapshot.documents) {
                val cartItem = doc.toObject(CartItem::class.java)?.copy(id = doc.id)
                if (cartItem != null) {
                    // Get product details
                    val productResult = productRepository.getProductById(cartItem.productId)
                    if (productResult.isSuccess) {
                        val product = productResult.getOrNull()
                        cartItems.add(cartItem.copy(product = product))
                    }
                }
            }

            Result.success(cartItems)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun addToCart(productId: String, userId: String, quantity: Int = 1): Result<Unit> {
        return try {
            // Check if item already exists in cart
            val existingItems = firestore.collection("cart")
                .whereEqualTo("userId", userId)
                .whereEqualTo("productId", productId)
                .get()
                .await()

            if (existingItems.documents.isNotEmpty()) {
                // Update quantity
                val existingItem = existingItems.documents.first()
                val currentQuantity = existingItem.getLong("quantity")?.toInt() ?: 0
                existingItem.reference.update("quantity", currentQuantity + quantity).await()
            } else {
                // Add new item
                val cartItem = CartItem(
                    productId = productId,
                    quantity = quantity,
                    userId = userId
                )
                firestore.collection("cart").add(cartItem).await()
            }

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateCartItemQuantity(cartItemId: String, quantity: Int): Result<Unit> {
        return try {
            if (quantity <= 0) {
                firestore.collection("cart").document(cartItemId).delete().await()
            } else {
                firestore.collection("cart").document(cartItemId)
                    .update("quantity", quantity).await()
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun removeFromCart(cartItemId: String): Result<Unit> {
        return try {
            firestore.collection("cart").document(cartItemId).delete().await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun clearCart(userId: String): Result<Unit> {
        return try {
            val snapshot = firestore.collection("cart")
                .whereEqualTo("userId", userId)
                .get()
                .await()

            for (doc in snapshot.documents) {
                doc.reference.delete().await()
            }

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
