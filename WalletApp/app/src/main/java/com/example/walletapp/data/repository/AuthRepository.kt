package com.example.walletapp.data.repository

import android.util.Patterns
import com.example.walletapp.data.datasource.AuthDataSource
import com.example.walletapp.domain.model.User

/**
 * Created by Fathima Shifna K on 07/08/2026.
 */

class AuthRepository(
    private val dataSource: AuthDataSource
) {

    suspend fun login(
        email: String,
        password: String
    ): Result<User> {

        if (email.isBlank()) {
            return Result.failure(
                LoginValidationException(
                    "Email cannot be empty"
                )
            )
        }

        if (!Patterns.EMAIL_ADDRESS
                .matcher(email.trim())
                .matches()
        ) {
            return Result.failure(
                LoginValidationException(
                    "Enter a valid email address"
                )
            )
        }

        if (password.isBlank()) {
            return Result.failure(
                LoginValidationException(
                    "Password cannot be empty"
                )
            )
        }
        val authUser = dataSource.login(
            email = email.trim(),
            password = password
        )

        if (authUser == null) {
            return Result.failure(
                InvalidCredentialsException()
            )
        }

        val user = User(
            email = authUser.email,
            name = authUser.name,
            password = authUser.password
        )

        return Result.success(user)
    }

}
class LoginValidationException(
    message: String
) : Exception(message)

class InvalidCredentialsException :
    Exception("Invalid email or password")