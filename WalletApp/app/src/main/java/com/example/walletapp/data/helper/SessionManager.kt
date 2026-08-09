package com.example.walletapp.data.helper

import android.content.Context
import androidx.core.content.edit

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
class SessionManager(private val context: Context) {
    private val sharedPreferences = context.getSharedPreferences("wallet_session", Context.MODE_PRIVATE)

    fun saveToken(token: String) {
        sharedPreferences.edit { putString("auth_token", token) }
    }
    fun getToken(): String? {
        return sharedPreferences.getString("auth_token", null)
    }
    fun logout() {
        sharedPreferences.edit { remove("auth_token") }
    }
}