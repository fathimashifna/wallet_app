package com.example.walletapp.data.helper

import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
fun FormatCurrency(amount: Double, currencyCode: String) : String{
    val formatter  = NumberFormat.getCurrencyInstance(Locale.US)

    formatter.currency = Currency.getInstance(currencyCode)

    return formatter.format(amount)

}