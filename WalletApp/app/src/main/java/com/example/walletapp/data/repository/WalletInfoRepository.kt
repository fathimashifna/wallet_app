package com.example.walletapp.data.repository

import com.example.walletapp.data.datasource.WalletDataSource
import com.example.walletapp.data.model.WalletAccountInfo

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */

class WalletInfoRepository(private val dataSource: WalletDataSource) {

    suspend fun getWalletInfo(walletId: String) : Result<WalletAccountInfo?> {
        val walletInfo = dataSource.getWalletInfoById(walletId)
        return (Result.success(walletInfo))
    }
}