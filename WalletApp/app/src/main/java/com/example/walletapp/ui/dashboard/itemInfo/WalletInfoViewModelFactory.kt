package com.example.walletapp.ui.dashboard.itemInfo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.walletapp.data.repository.WalletInfoRepository

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
class WalletInfoViewModelFactory(private val repository: WalletInfoRepository)
    : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                WalletInfoViewModel::class.java
            )
        ) {
            return WalletInfoViewModel(
                repository = repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}