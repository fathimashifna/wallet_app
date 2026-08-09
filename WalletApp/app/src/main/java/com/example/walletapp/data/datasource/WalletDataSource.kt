package com.example.walletapp.data.datasource

import android.content.Context
import com.example.walletapp.data.model.WalletAccountInfo
import com.example.walletapp.data.model.WalletAccountInfoResponse
import com.example.walletapp.data.model.WalletDetResponse
import com.example.walletapp.data.model.WalletDetails
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
class WalletDataSource ( private val context: Context
) {

    private val json = Json {
        ignoreUnknownKeys = true
    }

    suspend fun getWalletDetails(): List<WalletDetails> {

        delay(1000)

        val jsonString = context.assets
            .open("walletAccount.json")
            .bufferedReader()
            .use { it.readText() }

        val response =
            json.decodeFromString<WalletDetResponse>(
                jsonString
            )

        return response.wallets
    }
    suspend fun getWalletInfoById(walletId : String): WalletAccountInfo? {

        delay(1000)

        val jsonString = context.assets
            .open("walletAccountDetails.json")
            .bufferedReader()
            .use { it.readText() }

        val response =
            json.decodeFromString<WalletAccountInfoResponse>(
                jsonString
            )

        return response.walletDetails.firstOrNull {
            it.walletId == walletId
        }
    }
}
