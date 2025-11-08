package com.decade.electronicshop.data.repository

import android.util.Log
import com.decade.electronicshop.data.models.Product
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class ProductRepository(
    private val firestore: FirebaseFirestore
) {

    suspend fun getProducts(): Result<List<Product>> {
        return try {
            Log.d("ProductRepository", "🔄 Fetching products from Firestore...")

            val snapshot = firestore.collection("products")
                .get()
                .await()

            Log.d("ProductRepository", "📦 Snapshot received: ${snapshot.size()} documents")

            val products = snapshot.documents.mapNotNull { doc ->
                try {
                    Log.d("ProductRepository", "📄 Processing document: ${doc.id}")
                    Log.d("ProductRepository", "   Data: ${doc.data}")

                    val product = doc.toObject(Product::class.java)?.copy(id = doc.id)

                    if (product != null) {
                        Log.d("ProductRepository", "✅ Product parsed: ${product.name} - ${product.imageUrl}")
                    } else {
                        Log.w("ProductRepository", "⚠️ Failed to parse document: ${doc.id}")
                    }

                    product
                } catch (e: Exception) {
                    Log.e("ProductRepository", "❌ Error parsing document ${doc.id}: ${e.message}", e)
                    null
                }
            }

            Log.d("ProductRepository", "✅ Successfully loaded ${products.size} products")
            Result.success(products)
        } catch (e: Exception) {
            Log.e("ProductRepository", "❌ Error fetching products: ${e.message}", e)
            Result.failure(e)
        }
    }

    suspend fun searchProducts(query: String): Result<List<Product>> {
        return try {
            // Get all products first, then filter locally (no index needed)
            val snapshot = firestore.collection("products")
                .get()
                .await()

            val products = snapshot.documents.mapNotNull { doc ->
                doc.toObject(Product::class.java)?.copy(id = doc.id)
            }.filter { product ->
                product.name.contains(query, ignoreCase = true) ||
                product.description.contains(query, ignoreCase = true)
            }

            Result.success(products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getProductById(productId: String): Result<Product> {
        return try {
            val document = firestore.collection("products").document(productId).get().await()
            val product = document.toObject(Product::class.java)?.copy(id = document.id)
            if (product != null) {
                Result.success(product)
            } else {
                Result.failure(Exception("Không tìm thấy sản phẩm"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getProductsByCategory(category: String): Result<List<Product>> {
        return try {
            val snapshot = firestore.collection("products")
                .whereEqualTo("category", category)
                .get()
                .await()

            val products = snapshot.documents.mapNotNull { doc ->
                doc.toObject(Product::class.java)?.copy(id = doc.id)
            }
            Result.success(products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
