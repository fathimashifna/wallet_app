package com.example.walletapp

import com.example.walletapp.data.helper.SessionManager
import com.example.walletapp.data.repository.AuthRepository
import com.example.walletapp.domain.model.User
import com.example.walletapp.ui.login.LoginViewModel
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNull
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.any
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.verifyNoInteractions
import org.mockito.kotlin.whenever

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {
    private lateinit var repository: AuthRepository
    private lateinit var sessionManager: SessionManager
    private lateinit var viewModel: LoginViewModel

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = mock()
        sessionManager = mock()
        viewModel = LoginViewModel(repository, sessionManager)
    }
    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
    @Test
    fun `onEmailChanged updates email in uiState`() {
        viewModel.onEmailChanged("test@sample.com")
        val state = viewModel.uiState.value
        assertEquals("test@sample.com",state.email)
        assertNull(state.errorMessage)
    }
    @Test
    fun `onPasswordChanged updates password in uiState`() {
        viewModel.onPasswordChanged("password123")
        val state = viewModel.uiState.value
        assertEquals("password123",state.password)
        assertNull(state.errorMessage)
        assertFalse(state.isLoading)
        verifyNoInteractions(repository)
    }
    @Test
    fun `login sets errorMessage when email is empty`() {
        viewModel.onEmailChanged("")
        viewModel.onPasswordChanged("password123")
        viewModel.login()
        val state = viewModel.uiState.value
        assertEquals("Email cannot be empty", state.errorMessage)
        assertFalse(state.isLoading)
        verifyNoInteractions(repository)
    }
    @Test
    fun `login sets errorMessage when password is empty`() {
        viewModel.onEmailChanged("test@sample.com")
        viewModel.onPasswordChanged("")
        viewModel.login()
        val state = viewModel.uiState.value
        assertEquals("Password cannot be empty", state.errorMessage)
        assertFalse(state.isLoading)
        verifyNoInteractions(repository)
    }
    @Test
    fun `login sets errorMessage when email is invalid`() {
        viewModel.onEmailChanged("invalid-email")
        viewModel.onPasswordChanged("password123")
        viewModel.login()
        val state = viewModel.uiState.value
        assertEquals("Enter a valid email address", state.errorMessage)
        assertFalse(state.isLoading)
        verifyNoInteractions(repository)
    }
    @Test
    fun `login success updates state and saves token`() = runTest {

        val email = "test@gmail.com"
        val password = "password123"

        val user = User(
            name = "Test User",
            email = email,
            password = password,
        )
        whenever(
            repository.login(
                email = email,
                password = password
            )
        ).thenReturn(Result.success(user))

        viewModel.onEmailChanged(email)
        viewModel.onPasswordChanged(password)

        viewModel.login()

        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertTrue(state.isLoginSuccessful)
        assertNull(state.errorMessage)

        verify(repository).login(
            email = email,
            password = password
        )

        verify(sessionManager).saveToken("auth_token")
    }
    @Test
    fun `login failure updates state with error message`() = runTest {
        val email = "test@gmail.com"
        val password = "wrongpassword"
        val errorMessage = "Invalid credentials"

        whenever(
            repository.login(
                email = email,
                password = password
            )
        ).thenReturn(
            Result.failure(Exception(errorMessage))
        )

        viewModel.onEmailChanged(email)
        viewModel.onPasswordChanged(password)

        viewModel.login()


        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertFalse(state.isLoginSuccessful)

        assertEquals(
            errorMessage,
            state.errorMessage
        )

        assertEquals("", state.email)
        assertEquals("", state.password)

        verify(repository).login(
            email = email,
            password = password
        )

        verify(sessionManager, never()).saveToken(any())
    }

}