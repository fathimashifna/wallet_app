package com.example.walletapp.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.walletapp.data.repository.WalletRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
class WalletDashboardViewModel (private val repository: WalletRepository) : ViewModel(){
    private val _uiState =  MutableStateFlow(WalletDashboardUiState())
    val uiState: StateFlow<WalletDashboardUiState> =
        _uiState.asStateFlow()
    init {
        loadWalletData()
    }

    private fun loadWalletData(){

        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true,
                    errorMessage = null)
            }
            repository.getWalletData().onSuccess {  wallets ->

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        wallets = wallets,
                    )
                }
            }
                .onFailure { exception ->

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage =
                                exception.message ?: "Failed to load wallets"
                        )
                    }
                }
        }
    }
    fun logOut() {
       viewModelScope.launch {
           repository.logout()
       }
    }
}