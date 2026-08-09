package com.example.walletapp.data.datasource


import android.content.Context
import com.example.walletapp.data.model.AuthResponse
import com.example.walletapp.data.model.AuthUser
import kotlinx.coroutines.delay
import kotlinx.serialization.json.Json
/**
 * Created by Fathima Shifna K on 07/08/2026.
 */


class AuthDataSource(
    private val context: Context
) {


    private val json = Json {
        ignoreUnknownKeys = true
    }

    suspend fun login(
        email: String,
        password: String
    ): AuthUser? {

        delay(1000)

        val jsonString = context.assets
            .open("auth.json")
            .bufferedReader()
            .use { it.readText() }

        val response =
            json.decodeFromString<AuthResponse>(
                jsonString
            )

        return response.users.firstOrNull { user ->
            user.email.equals(
                email.trim(),
                ignoreCase = true
            ) && user.password == password
        }
    }
}