package com.example.walletapp.data.model

import kotlinx.serialization.Serializable

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
@Serializable
class WalletDetResponse (val wallets : List<WalletDetails>)
@Serializable
data class WalletDetails(
    val walletId: String,
    val walletName: String,
    val walletBalance: Double,
    val walletCurrency: String
)