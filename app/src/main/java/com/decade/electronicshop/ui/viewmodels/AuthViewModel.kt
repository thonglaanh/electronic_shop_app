package com.decade.electronicshop.ui.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.decade.electronicshop.data.models.User
import com.decade.electronicshop.data.repository.AuthRepository
import com.decade.electronicshop.ui.utils.UIEvent
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class AuthViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    private val firestore = FirebaseFirestore.getInstance()
    private val authRepository = AuthRepository(auth, firestore)

    private val _uiState = mutableStateOf(AuthUiState())
    val uiState: State<AuthUiState> = _uiState

    private val _currentUser = mutableStateOf<User?>(null)
    val currentUser: State<User?> = _currentUser

    private val _uiEvent = MutableSharedFlow<UIEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    init {
        checkAuthStatus()
    }

    private fun checkAuthStatus() {
        val firebaseUser = auth.currentUser
        if (firebaseUser != null) {
            viewModelScope.launch {
                try {
                    val userDoc = firestore.collection("users")
                        .document(firebaseUser.uid)
                        .get()
                        .await()

                    if (userDoc.exists()) {
                        _currentUser.value = userDoc.toObject(User::class.java)
                        _uiState.value = _uiState.value.copy(isSignedIn = true)
                    }
                } catch (e: Exception) {
                    // User document not found, just use basic info
                    _currentUser.value = User(
                        uid = firebaseUser.uid,
                        email = firebaseUser.email ?: "",
                        fullName = firebaseUser.displayName ?: "User"
                    )
                    _uiState.value = _uiState.value.copy(isSignedIn = true)
                }
            }
        }
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

            try {
                val result = authRepository.signIn(email, password)

                if (result.isSuccess) {
                    _currentUser.value = result.getOrNull()
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isSignedIn = true
                    )
                    _uiEvent.emit(UIEvent.Success("✅ Đăng nhập thành công!"))
                } else {
                    val errorMsg = result.exceptionOrNull()?.message ?: "Đăng nhập thất bại"
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = errorMsg
                    )
                    _uiEvent.emit(UIEvent.Error("❌ $errorMsg"))
                }
            } catch (e: Exception) {
                val errorMsg = e.message ?: "Lỗi không xác định"
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = errorMsg
                )
                _uiEvent.emit(UIEvent.Error("❌ $errorMsg"))
            }
        }
    }

    fun signUp(email: String, password: String, fullName: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

            try {
                val result = authRepository.signUp(email, password, fullName)

                if (result.isSuccess) {
                    _currentUser.value = result.getOrNull()
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isSignedIn = true
                    )
                    _uiEvent.emit(UIEvent.Success("✅ Đăng ký thành công! Chào mừng $fullName"))
                } else {
                    val errorMsg = result.exceptionOrNull()?.message ?: "Đăng ký thất bại"
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = errorMsg
                    )
                    _uiEvent.emit(UIEvent.Error("❌ $errorMsg"))
                }
            } catch (e: Exception) {
                val errorMsg = e.message ?: "Lỗi không xác định"
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = errorMsg
                )
                _uiEvent.emit(UIEvent.Error("❌ $errorMsg"))
            }
        }
    }

    fun signOut() {
        authRepository.signOut()
        _currentUser.value = null
        _uiState.value = AuthUiState()
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class AuthUiState(
    val isLoading: Boolean = false,
    val isSignedIn: Boolean = false,
    val errorMessage: String? = null
)
