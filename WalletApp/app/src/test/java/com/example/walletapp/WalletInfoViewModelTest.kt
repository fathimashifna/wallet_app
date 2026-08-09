package com.example.walletapp

import com.example.walletapp.data.model.WalletAccountInfo
import com.example.walletapp.data.model.WalletTransaction
import com.example.walletapp.data.repository.WalletInfoRepository
import com.example.walletapp.ui.dashboard.itemInfo.WalletInfoViewModel
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertNotNull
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
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import java.time.LocalDate

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class WalletInfoViewModelTest {

    private lateinit var repository: WalletInfoRepository
    private lateinit var viewModel: WalletInfoViewModel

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
    fun `loadWalletInfo success updates state with filtered and sorted transactions`() =
        runTest {

            val walletId = "wallet123"

            val today = LocalDate.now()

            val recentTransaction = WalletTransaction(
                id = "1",
                date = today.minusDays(5).toString(),
                amount = 1200.00,
                type = "Credit",
                description = "Salary",
                balance = 5000.00
            )


            val anotherRecentTransaction =WalletTransaction(
                id = "3",
                date = today.minusDays(10).toString(),
                amount = 1200.00,
                type = "Credit",
                description = "Salary",
                balance = 5000.00
            )
            val olderTransaction = WalletTransaction(
                id = "2",
                date = today.minusDays(40).toString(),
                amount = 1600.00,
                type = "Credit",
                description = "Salary",
                balance = 5000.00
            )
            val wallet = WalletAccountInfo(
                walletId = walletId,
                walletName = "My Wallet",
                walletBalance = 5000.00,
                walletCurrency = "USD",
                transactions = listOf(
                    olderTransaction,
                    anotherRecentTransaction,
                    recentTransaction,
                )
            )

            whenever(
                repository.getWalletInfo(walletId)
            ).thenReturn(
                Result.success(wallet)
            )

            viewModel = WalletInfoViewModel(repository)

            viewModel.loadWalletInfo(walletId)

            advanceUntilIdle()

            val state = viewModel.uiState.value

            assertFalse(state.isLoading)
            assertNull(state.errorMessage)
            assertNotNull(state.walletInfo)

            val transactions =
                state.walletInfo!!.transactions

            assertEquals(2, transactions.size)

            assertEquals(
                today.minusDays(5).toString(),
                transactions[0].date
            )

            assertEquals(
                today.minusDays(10).toString(),
                transactions[1].date
            )

            verify(repository).getWalletInfo(walletId)
        }



    @Test
    fun `loadWalletInfo null result updates error state`() = runTest {

        val walletId = "wallet123"

        whenever(
            repository.getWalletInfo(walletId)
        ).thenReturn(
            Result.success(null)
        )

        viewModel = WalletInfoViewModel(repository)

        viewModel.loadWalletInfo(walletId)

        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertNull(state.walletInfo)

        assertEquals(
            "No records found",
            state.errorMessage
        )

        verify(repository).getWalletInfo(walletId)
    }

    @Test
    fun `loadWalletInfo failure updates error state`() = runTest {

        val walletId = "wallet123"

        whenever(
            repository.getWalletInfo(walletId)
        ).thenReturn(
            Result.failure(
                Exception("Network error")
            )
        )

        viewModel = WalletInfoViewModel(repository)

        viewModel.loadWalletInfo(walletId)

        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertFalse(state.isLoading)
        assertNull(state.walletInfo)

        assertEquals(
            "No records found",
            state.errorMessage
        )

        verify(repository).getWalletInfo(walletId)
    }

    @Test
    fun `loadWalletInfo calls repository with correct wallet id`() =
        runTest {

            val walletId = "wallet123"

            whenever(
                repository.getWalletInfo(walletId)
            ).thenReturn(
                Result.success(null)
            )

            viewModel = WalletInfoViewModel(repository)

            viewModel.loadWalletInfo(walletId)

            advanceUntilIdle()

            verify(repository).getWalletInfo(walletId)
        }
}