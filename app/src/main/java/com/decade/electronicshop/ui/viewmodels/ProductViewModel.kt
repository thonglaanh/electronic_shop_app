package com.decade.electronicshop.ui.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.decade.electronicshop.data.models.Product
import com.decade.electronicshop.data.repository.ProductRepository
import com.decade.electronicshop.ui.utils.UIEvent
import com.decade.electronicshop.utils.SampleData
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val firestore = FirebaseFirestore.getInstance()
    private val productRepository = ProductRepository(firestore)

    private val _uiState = mutableStateOf(ProductUiState())
    val uiState: State<ProductUiState> = _uiState

    private val _searchQuery = mutableStateOf("")
    val searchQuery: State<String> = _searchQuery

    private val _uiEvent = MutableSharedFlow<UIEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                android.util.Log.d("ProductViewModel", "🔄 Starting to load products from Firebase...")

                val result = productRepository.getProducts()

                android.util.Log.d("ProductViewModel", "📦 Result received: isSuccess=${result.isSuccess}")

                if (result.isSuccess) {
                    val products = result.getOrNull() ?: emptyList()
                    android.util.Log.d("ProductViewModel", "✅ Loaded ${products.size} products from Firebase")

                    products.forEachIndexed { index, product ->
                        android.util.Log.d("ProductViewModel", "  [$index] ${product.name} - ${product.price} - ${product.imageUrl}")
                    }

                    if (products.isEmpty()) {
                        android.util.Log.w("ProductViewModel", "⚠️ No products in Firebase, using sample data")
                        _uiEvent.emit(UIEvent.ShowToast("📦 Không có sản phẩm. Đang hiển thị dữ liệu mẫu"))
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            products = SampleData.sampleProducts,
                            filteredProducts = SampleData.sampleProducts
                        )
                    } else {
                        _uiEvent.emit(UIEvent.Success("✅ Đã tải ${products.size} sản phẩm"))
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            products = products,
                            filteredProducts = products
                        )
                    }
                } else {
                    val error = result.exceptionOrNull()
                    android.util.Log.e("ProductViewModel", "❌ Error loading products: ${error?.message}", error)
                    _uiEvent.emit(UIEvent.Error("⚠️ Lỗi tải sản phẩm: ${error?.message}"))

                    // Fallback to sample data
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        products = SampleData.sampleProducts,
                        filteredProducts = SampleData.sampleProducts,
                        errorMessage = error?.message
                    )
                }
            } catch (e: Exception) {
                android.util.Log.e("ProductViewModel", "💥 Exception loading products", e)
                _uiEvent.emit(UIEvent.Error("⚠️ Lỗi: ${e.message}"))

                // Fallback to sample data
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    products = SampleData.sampleProducts,
                    filteredProducts = SampleData.sampleProducts,
                    errorMessage = e.message
                )
            }
        }
    }

    fun searchProducts(query: String) {
        _searchQuery.value = query

        if (query.isBlank()) {
            _uiState.value = _uiState.value.copy(filteredProducts = _uiState.value.products)
        } else {
            viewModelScope.launch {
                try {
                    val result = productRepository.searchProducts(query)

                    if (result.isSuccess) {
                        _uiState.value = _uiState.value.copy(
                            filteredProducts = result.getOrNull() ?: emptyList()
                        )
                    } else {
                        // Local search fallback
                        val filtered = _uiState.value.products.filter {
                            it.name.contains(query, ignoreCase = true) ||
                            it.description.contains(query, ignoreCase = true)
                        }
                        _uiState.value = _uiState.value.copy(filteredProducts = filtered)
                    }
                } catch (e: Exception) {
                    // Local search fallback
                    val filtered = _uiState.value.products.filter {
                        it.name.contains(query, ignoreCase = true) ||
                        it.description.contains(query, ignoreCase = true)
                    }
                    _uiState.value = _uiState.value.copy(filteredProducts = filtered)
                }
            }
        }
    }

    fun filterByCategory(category: String?) {
        if (category == null) {
            _uiState.value = _uiState.value.copy(
                filteredProducts = _uiState.value.products,
                selectedCategory = null
            )
        } else {
            viewModelScope.launch {
                try {
                    val result = productRepository.getProductsByCategory(category)

                    if (result.isSuccess) {
                        _uiState.value = _uiState.value.copy(
                            filteredProducts = result.getOrNull() ?: emptyList(),
                            selectedCategory = category
                        )
                    } else {
                        // Local filter fallback
                        val filtered = _uiState.value.products.filter { it.category == category }
                        _uiState.value = _uiState.value.copy(
                            filteredProducts = filtered,
                            selectedCategory = category
                        )
                    }
                } catch (e: Exception) {
                    // Local filter fallback
                    val filtered = _uiState.value.products.filter { it.category == category }
                    _uiState.value = _uiState.value.copy(
                        filteredProducts = filtered,
                        selectedCategory = category
                    )
                }
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class ProductUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val filteredProducts: List<Product> = emptyList(),
    val selectedCategory: String? = null,
    val errorMessage: String? = null
)
