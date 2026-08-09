package com.example.walletapp.ui.login


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.walletapp.data.helper.SessionManager
import com.example.walletapp.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Created by Fathima Shifna K on 07/08/2026.
 */

class LoginViewModel(
    private val repository: AuthRepository,
    private val sessionManager: SessionManager
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(LoginUiState())

    val uiState: StateFlow<LoginUiState> =
        _uiState.asStateFlow()

    fun onEmailChanged(email: String) {

        _uiState.update {
            it.copy(
                email = email,
                errorMessage = null
            )
        }
    }

    fun onPasswordChanged(password: String) {

        _uiState.update {
            it.copy(
                password = password,
                errorMessage = null
            )
        }
    }

    fun login() {

        val state = _uiState.value

        if (state.isLoading) {
            return
        }

        val validationError = validateInput(
            email = state.email,
            password = state.password
        )

        if (validationError != null) {

            _uiState.value = state.copy(
                errorMessage = validationError
            )

            return
        }

        viewModelScope.launch {

            _uiState.value =
                _uiState.value.copy(
                    isLoading = true,
                    errorMessage = null
                )

            val result = repository.login(
                email = state.email.trim(),
                password = state.password
            )

            result.onSuccess {

                _uiState.value =
                    _uiState.value.copy(
                        isLoading = false,
                        isLoginSuccessful = true
                    )
                sessionManager.saveToken("auth_token")

            }
                .onFailure { exception ->

                    _uiState.value =
                        _uiState.value.copy(
                            isLoading = false,
                            email = "",
                            password = "",
                            errorMessage =
                                exception.message
                                    ?: "Login failed"
                        )
                }
        }
    }

    private fun validateInput(
        email: String,
        password: String
    ): String? {

        if (email.isBlank()) {
            return "Email cannot be empty"
        }

        if (!isValidEmail(email)) {
            return "Enter a valid email address"
        }

        if (password.isBlank()) {
            return "Password cannot be empty"
        }

        return null
    }
}
private fun isValidEmail(email: String): Boolean {
    return Regex(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
    ).matches(email.trim())
}