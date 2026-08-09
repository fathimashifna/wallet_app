package com.example.walletapp.ui.dashboard

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.walletapp.data.helper.FormatCurrency
import com.example.walletapp.data.model.WalletDetails

/**
 * Created by Fathima Shifna K on 08/08/2026.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WalletDashboardScreen(
    uiState: WalletDashboardUiState,
    onWalletClicked: (WalletDetails) -> Unit,
    onLogoutClicked: () -> Unit
) {
    var showLogoutDialog by remember {
        mutableStateOf(false)
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "My Wallet",
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(
                        onClick = {
                            showLogoutDialog = true
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = "Logout"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {

                when {
                    uiState.isLoading -> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ){
                            CircularProgressIndicator()
                        }
                    }
                    uiState.wallets.isEmpty() -> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No wallets available",
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }

                    else -> {
                        WalletDashboard(
                            uiState = uiState,
                            onWalletClicked = onWalletClicked
                        )
                    }
                }
            }
        }
    }
    if(showLogoutDialog){
        AlertDialog(onDismissRequest = {
            showLogoutDialog = false
        },
            title = {
                Text(text = "Logout")
            },
            text = {
                Text(text = "Are you sure you want to logout?")
            },
            confirmButton = {
                Text(
                    text = "Yes",
                    modifier = Modifier
                        .clickable {
                            showLogoutDialog = false
                            onLogoutClicked()
                        }
                        .padding(8.dp)
                )
            },
            dismissButton = {
                Text(
                    text = "No",
                    modifier = Modifier
                        .clickable {
                            showLogoutDialog = false
                        }
                        .padding(8.dp)
                )
            }
        )
    }
}
@Composable
fun WalletDashboard(
    uiState: WalletDashboardUiState,
    onWalletClicked: (WalletDetails) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = uiState.wallets,
                    key = { it.walletId }
                ) { wallet ->

                    WalletCard(
                        wallet = wallet,
                        onClick = {
                            onWalletClicked(wallet)
                        }
                    )
                }
            }
        }
    }
}
@Composable
fun WalletCard(
    wallet: WalletDetails,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = wallet.walletName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = FormatCurrency(wallet.walletBalance,
                    wallet.walletCurrency),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
