package com.example.walletapp.ui.dashboard.itemInfo

import com.example.walletapp.data.model.WalletAccountInfo

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
data class WalletInfoUiState(
    val isLoading: Boolean = false,
    val walletInfo: WalletAccountInfo? = null,
    val errorMessage: String? = null
)