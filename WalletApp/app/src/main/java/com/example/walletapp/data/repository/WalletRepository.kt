package com.example.walletapp.data.repository

import com.example.walletapp.data.datasource.WalletDataSource
import com.example.walletapp.data.helper.SessionManager
import com.example.walletapp.data.model.WalletDetails

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */

class WalletRepository(private val dataSource: WalletDataSource,
    private val sessionManager: SessionManager
) {


    suspend fun getWalletData(): Result<List<WalletDetails>> {
        val walletDetails = dataSource.getWalletDetails()
        return (Result.success(walletDetails))
    }
    suspend fun  logout() {
        sessionManager.logout()
    }
}