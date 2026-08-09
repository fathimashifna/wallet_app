package com.example.walletapp.ui.dashboard

import com.example.walletapp.data.model.WalletDetails

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
data class WalletDashboardUiState (
    val isLoading: Boolean = false,
    val wallets: List<WalletDetails> = emptyList(),
    val errorMessage: String? = null
)