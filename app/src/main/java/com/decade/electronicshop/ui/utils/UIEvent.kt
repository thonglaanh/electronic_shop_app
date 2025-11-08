package com.decade.electronicshop.ui.utils

sealed class UIEvent {
    data class ShowToast(val message: String) : UIEvent()
    data class ShowSnackbar(val message: String, val actionLabel: String? = null) : UIEvent()
    data class Success(val message: String) : UIEvent()
    data class Error(val message: String) : UIEvent()
}

