package com.example.walletapp

import com.example.walletapp.data.model.WalletDetails
import com.example.walletapp.data.repository.WalletRepository
import com.example.walletapp.ui.dashboard.WalletDashboardViewModel
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNull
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
import org.mockito.Mockito.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class WalletDashboardViewModelTest {

        private lateinit var repository: WalletRepository
        private lateinit var viewModel: WalletDashboardViewModel

        private val testDispatcher = StandardTestDispatcher()

        @Before
        fun setup() {
            Dispatchers.setMain(testDispatcher)

            repository = mock()
        }

        @After
        fun tearDown() {
            Dispatchers.resetMain()
        }

        @Test
        fun `load wallet data success updates state with wallets`() = runTest {
            val wallets = listOf(
                WalletDetails("1", "Main Wallet", 1000.0,
                    "USD"),
                WalletDetails("2", "Sample Wallet", 1000.0,
                    "USD")
            )

            whenever(
                repository.getWalletData()
            ).thenReturn(
                Result.success(wallets)
            )

            viewModel = WalletDashboardViewModel(repository)

            advanceUntilIdle()

            val state = viewModel.uiState.value

            assertFalse(state.isLoading)
            assertEquals(wallets, state.wallets)
            assertNull(state.errorMessage)

            verify(repository).getWalletData()
        }

        @Test
        fun `load wallet data failure updates error message`() = runTest {
            val errorMessage = "Failed to load wallets"

            whenever(
                repository.getWalletData()
            ).thenReturn(
                Result.failure(
                    Exception(errorMessage)
                )
            )

            viewModel = WalletDashboardViewModel(repository)

            advanceUntilIdle()

            val state = viewModel.uiState.value

            assertFalse(state.isLoading)
            assertEquals(errorMessage, state.errorMessage)

            verify(repository).getWalletData()
        }

        @Test
        fun `load wallet data failure uses default error message`() = runTest {

            whenever(
                repository.getWalletData()
            ).thenReturn(
                Result.failure(
                    Exception()
                )
            )

            viewModel = WalletDashboardViewModel(repository)

            advanceUntilIdle()

            val state = viewModel.uiState.value

            assertFalse(state.isLoading)
            assertEquals(
                "Failed to load wallets",
                state.errorMessage
            )
        }

        @Test
        fun `refresh wallets calls repository again`() = runTest {
            val wallets = listOf(
                WalletDetails("1", "Main Wallet", 1000.0,
                    "USD"),
                WalletDetails("2", "Sample Wallet", 1000.0,
                    "USD")
            )

            whenever(
                repository.getWalletData()
            ).thenReturn(
                Result.success(wallets)
            )

            viewModel = WalletDashboardViewModel(repository)

            advanceUntilIdle()

            verify(
                repository,
                times(2)
            ).getWalletData()

            val state = viewModel.uiState.value

            assertFalse(state.isLoading)
            assertEquals(wallets, state.wallets)
            assertNull(state.errorMessage)
        }

        @Test
        fun `logout calls repository logout`() = runTest {
            whenever(
                repository.getWalletData()
            ).thenReturn(
                Result.success(emptyList())
            )

            viewModel = WalletDashboardViewModel(repository)

            advanceUntilIdle()

            viewModel.logOut()

            advanceUntilIdle()

            verify(repository).logout()
        }
    }