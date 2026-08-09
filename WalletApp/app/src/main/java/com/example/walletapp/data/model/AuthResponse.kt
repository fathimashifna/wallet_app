package com.example.walletapp.data.model

import kotlinx.serialization.Serializable

/**
 * Created by Fathima Shifna K on 07/08/2026.
 */
@Serializable
data class AuthResponse(val users:List<AuthUser>)

@Serializable
data class AuthUser(
    val name: String,
    val email: String,
    val password: String
)
