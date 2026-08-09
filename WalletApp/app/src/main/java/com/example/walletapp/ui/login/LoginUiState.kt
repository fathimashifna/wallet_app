package com.example.walletapp.ui.login

/**
 * Created by Fathima Shifna K on 07/08/2026.
 */

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isLoginSuccessful: Boolean = false
)