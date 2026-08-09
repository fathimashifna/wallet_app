package com.example.walletapp.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.walletapp.data.repository.WalletRepository

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
class WalletDashboardViewModelFactory(private val repository: WalletRepository)
    : ViewModelProvider.Factory {

        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(
            modelClass: Class<T>
        ): T {

            if (
                modelClass.isAssignableFrom(
                    WalletDashboardViewModel::class.java
                )
            ) {
                return WalletDashboardViewModel(
                    repository = repository
                ) as T
            }

            throw IllegalArgumentException(
                "Unknown ViewModel class"
            )
        }
    }