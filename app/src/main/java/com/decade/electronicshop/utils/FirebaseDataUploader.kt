package com.decade.electronicshop.utils

import com.decade.electronicshop.data.models.Product
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

/**
 * Helper class để upload sample data lên Firestore
 * Chỉ cần chạy một lần để populate database
 */
object FirebaseDataUploader {

    private val firestore = FirebaseFirestore.getInstance()

    /**
     * Upload tất cả sample products lên Firestore
     * Gọi function này trong app khi cần setup dữ liệu ban đầu
     */
    suspend fun uploadSampleProducts(): Result<String> {
        return try {
            val products = SampleData.sampleProducts
            var uploadedCount = 0

            products.forEach { product ->
                firestore.collection("products")
                    .document(product.id)
                    .set(product)
                    .await()
                uploadedCount++
            }

            Result.success("Đã upload $uploadedCount sản phẩm lên Firestore")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Xóa tất cả products trong Firestore
     * Sử dụng khi muốn reset database
     */
    suspend fun clearAllProducts(): Result<String> {
        return try {
            val snapshot = firestore.collection("products")
                .get()
                .await()

            var deletedCount = 0
            snapshot.documents.forEach { doc ->
                doc.reference.delete().await()
                deletedCount++
            }

            Result.success("Đã xóa $deletedCount sản phẩm")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Check xem Firestore đã có products chưa
     */
    suspend fun hasProducts(): Boolean {
        return try {
            val snapshot = firestore.collection("products")
                .limit(1)
                .get()
                .await()
            !snapshot.isEmpty
        } catch (e: Exception) {
            false
        }
    }
}
