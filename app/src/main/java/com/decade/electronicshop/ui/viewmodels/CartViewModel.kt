package com.decade.electronicshop.ui.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.decade.electronicshop.data.models.CartItem
import com.decade.electronicshop.data.repository.CartRepository
import com.decade.electronicshop.data.repository.ProductRepository
import com.decade.electronicshop.ui.utils.UIEvent
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class CartViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()
    private val productRepository = ProductRepository(firestore)
    private val cartRepository = CartRepository(firestore, productRepository)

    private val _uiState = mutableStateOf(CartUiState())
    val uiState: State<CartUiState> = _uiState

    private val _uiEvent = MutableSharedFlow<UIEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    init {
        loadCartItems()
    }

    fun loadCartItems() {
        val userId = auth.currentUser?.uid
        if (userId == null) {
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                cartItems = emptyList(),
                totalAmount = 0,
                errorMessage = "Vui lòng đăng nhập để sử dụng giỏ hàng"
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val result = cartRepository.getCartItems(userId)

                if (result.isSuccess) {
                    val cartItems = result.getOrNull() ?: emptyList()
                    val totalAmount = cartItems.sumOf {
                        (it.product?.price ?: 0L) * it.quantity
                    }

                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        cartItems = cartItems,
                        totalAmount = totalAmount
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = result.exceptionOrNull()?.message ?: "Không thể tải giỏ hàng"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = e.message ?: "Lỗi không xác định"
                )
            }
        }
    }

    fun addToCart(productId: String, quantity: Int = 1) {
        val userId = auth.currentUser?.uid
        if (userId == null) {
            viewModelScope.launch {
                _uiEvent.emit(UIEvent.Error("⚠️ Vui lòng đăng nhập để thêm vào giỏ hàng"))
            }
            _uiState.value = _uiState.value.copy(
                errorMessage = "Vui lòng đăng nhập để thêm vào giỏ hàng"
            )
            return
        }

        viewModelScope.launch {
            try {
                val result = cartRepository.addToCart(productId, userId, quantity)

                if (result.isSuccess) {
                    _uiEvent.emit(UIEvent.Success("✅ Đã thêm vào giỏ hàng!"))
                    loadCartItems() // Reload cart
                } else {
                    val errorMsg = result.exceptionOrNull()?.message ?: "Không thể thêm vào giỏ hàng"
                    _uiEvent.emit(UIEvent.Error("❌ $errorMsg"))
                    _uiState.value = _uiState.value.copy(errorMessage = errorMsg)
                }
            } catch (e: Exception) {
                val errorMsg = e.message ?: "Lỗi không xác định"
                _uiEvent.emit(UIEvent.Error("❌ $errorMsg"))
                _uiState.value = _uiState.value.copy(errorMessage = errorMsg)
            }
        }
    }

    fun updateQuantity(cartItemId: String, quantity: Int) {
        viewModelScope.launch {
            try {
                val result = cartRepository.updateCartItemQuantity(cartItemId, quantity)

                if (result.isSuccess) {
                    loadCartItems() // Reload cart
                } else {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = result.exceptionOrNull()?.message ?: "Không thể cập nhật số lượng"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = e.message ?: "Lỗi không xác định"
                )
            }
        }
    }

    fun removeFromCart(cartItemId: String) {
        viewModelScope.launch {
            try {
                val result = cartRepository.removeFromCart(cartItemId)

                if (result.isSuccess) {
                    _uiEvent.emit(UIEvent.Success("🗑️ Đã xóa khỏi giỏ hàng"))
                    loadCartItems() // Reload cart
                } else {
                    val errorMsg = result.exceptionOrNull()?.message ?: "Không thể xóa sản phẩm"
                    _uiEvent.emit(UIEvent.Error("❌ $errorMsg"))
                    _uiState.value = _uiState.value.copy(errorMessage = errorMsg)
                }
            } catch (e: Exception) {
                val errorMsg = e.message ?: "Lỗi không xác định"
                _uiEvent.emit(UIEvent.Error("❌ $errorMsg"))
                _uiState.value = _uiState.value.copy(errorMessage = errorMsg)
            }
        }
    }

    fun clearCart() {
        val userId = auth.currentUser?.uid ?: return

        viewModelScope.launch {
            try {
                val result = cartRepository.clearCart(userId)

                if (result.isSuccess) {
                    loadCartItems() // Reload cart
                } else {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = result.exceptionOrNull()?.message ?: "Không thể xóa giỏ hàng"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = e.message ?: "Lỗi không xác định"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class CartUiState(
    val isLoading: Boolean = false,
    val cartItems: List<CartItem> = emptyList(),
    val totalAmount: Long = 0,
    val errorMessage: String? = null
)
