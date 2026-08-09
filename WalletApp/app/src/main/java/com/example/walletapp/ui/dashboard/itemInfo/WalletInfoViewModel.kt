package com.example.walletapp.ui.dashboard.itemInfo

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.walletapp.data.repository.WalletInfoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
class WalletInfoViewModel(
    private val repository: WalletInfoRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(WalletInfoUiState())
    val uiState: StateFlow<WalletInfoUiState> =
        _uiState.asStateFlow()

    @RequiresApi(Build.VERSION_CODES.O)
    fun loadWalletInfo(walletId: String) {
        viewModelScope.launch {
            _uiState.value = WalletInfoUiState(isLoading = true)

            repository.getWalletInfo(walletId)
                .onSuccess { wallet ->

                    if (wallet != null) {

                        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
                        val today = LocalDate.now()
                        val thirtyDaysAgo = today.minusDays(30)

                        val filteredTransactions = wallet.transactions
                            .filter { transaction ->
                                val transactionDate =
                                    LocalDate.parse(transaction.date, formatter)

                                transactionDate in thirtyDaysAgo..today
                            }
                            .sortedByDescending { transaction ->
                                LocalDate.parse(transaction.date, formatter)
                            }

                        val updatedWallet = wallet.copy(
                            transactions = filteredTransactions
                        )

                        _uiState.value = WalletInfoUiState(
                            isLoading = false,
                            walletInfo = updatedWallet
                        )
                    } else {
                        _uiState.value = WalletInfoUiState(
                            isLoading = false,
                            walletInfo = null,
                            errorMessage = "No records found"
                        )
                    }
                }
                .onFailure {
                    _uiState.value = WalletInfoUiState(
                        isLoading = false,
                        errorMessage = "No records found",
                        walletInfo = null
                    )
                }
        }
    }
}