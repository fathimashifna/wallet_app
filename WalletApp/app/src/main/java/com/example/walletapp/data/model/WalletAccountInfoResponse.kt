package com.example.walletapp.data.model

import kotlinx.serialization.Serializable

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
@Serializable
class WalletAccountInfoResponse(val walletDetails: List<WalletAccountInfo>){
}

@Serializable
data class WalletAccountInfo(
    val walletId: String,
    val walletName: String,
    val walletBalance: Double,
    val walletCurrency: String,
    val transactions: List<WalletTransaction>){

}
@Serializable
data class WalletTransaction(
    val id: String,
    val date: String,
    val amount: Double,
    val type: String,
    val description: String,
    val balance: Double
)