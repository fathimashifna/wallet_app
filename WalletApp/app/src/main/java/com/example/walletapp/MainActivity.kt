package com.example.walletapp

import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.walletapp.data.datasource.AuthDataSource
import com.example.walletapp.data.datasource.WalletDataSource
import com.example.walletapp.data.helper.SessionManager
import com.example.walletapp.data.repository.AuthRepository
import com.example.walletapp.data.repository.WalletInfoRepository
import com.example.walletapp.data.repository.WalletRepository
import com.example.walletapp.ui.dashboard.WalletDashboardScreen
import com.example.walletapp.ui.dashboard.WalletDashboardViewModel
import com.example.walletapp.ui.dashboard.WalletDashboardViewModelFactory
import com.example.walletapp.ui.dashboard.itemInfo.WalletInfoScreen
import com.example.walletapp.ui.dashboard.itemInfo.WalletInfoViewModel
import com.example.walletapp.ui.dashboard.itemInfo.WalletInfoViewModelFactory
import com.example.walletapp.ui.login.LoginScreen
import com.example.walletapp.ui.login.LoginViewModel
import com.example.walletapp.ui.login.LoginViewModelFactory
import com.example.walletapp.ui.navigation.Screen
import com.example.walletapp.ui.splash.SplashScreen
import com.example.walletapp.ui.theme.WalletAppTheme

class MainActivity : ComponentActivity() {

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            WalletAppTheme {
                AppNavigation()
            }
        }
    }
}
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val context = LocalContext.current
    val applicationContext = context.applicationContext
    NavHost(
        navController = navController,
        startDestination = Screen.SplashScreen.route
    ) {

        composable(Screen.SplashScreen.route) {
            SplashScreen(
                onSplashFinished = {
                    val sessionManager = SessionManager(context = applicationContext)
                    val token = sessionManager.getToken()
                    if (token.isNullOrEmpty()) {
                        navController.navigate(Screen.LoginScreen.route) {
                            popUpTo(Screen.SplashScreen.route) {
                                inclusive = true
                            }
                        }
                    } else {
                        navController.navigate(Screen.WalletDashboardScreen.route) {
                            popUpTo(Screen.SplashScreen.route) {
                                inclusive = true
                            }
                        }
                    }
                }
            )
        }

        composable(Screen.LoginScreen.route) {
            val dataSource = AuthDataSource(
                context = applicationContext
            )

            val repository = AuthRepository(
                dataSource = dataSource
            )
            val sessionManager = SessionManager(context = applicationContext)
            val loginViewModel: LoginViewModel =
                viewModel(
                    factory =
                        LoginViewModelFactory(
                            repository = repository,
                            sessionManager = sessionManager
                        )
                )

            val uiState by loginViewModel
                .uiState
                .collectAsState()

            LoginScreen(
                uiState = uiState,

                onEmailChanged =
                    loginViewModel::onEmailChanged,

                onPasswordChanged =
                    loginViewModel::onPasswordChanged,

                onLoginClicked =
                    loginViewModel::login,

                onLoginSuccessful = {
                    navController.navigate(Screen.WalletDashboardScreen.route){
                        popUpTo (Screen.LoginScreen.route){
                            inclusive = true
                        }
                    }
                }

            )
        }

        composable(Screen.WalletDashboardScreen.route) {
            val dataSource = WalletDataSource(
                context = applicationContext
            )
            val sessionManager = SessionManager(context = applicationContext)
            val repository = WalletRepository(
                dataSource = dataSource,
                sessionManager = sessionManager
            )
            val viewModel: WalletDashboardViewModel =
                viewModel(
                    factory =
                        WalletDashboardViewModelFactory(
                            repository = repository
                        )
                )
            val uiState by viewModel
                .uiState
                .collectAsState()
            WalletDashboardScreen(
                onWalletClicked = { wallet ->
                    navController.navigate(Screen.WalletInfoScreen.createRoute(wallet.walletId))

                },
                uiState = uiState,
                onLogoutClicked = {
                    viewModel.logOut()
                    navController.navigate(Screen.LoginScreen.route) {
                        popUpTo(Screen.WalletDashboardScreen.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable(
            route = Screen.WalletInfoScreen.route,
            arguments = listOf(
                navArgument("walletId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val walletId = backStackEntry.arguments?.getString("walletId")

            if (walletId != null) {
                val dataSource = WalletDataSource(
                    context = applicationContext
                )
                val repository = WalletInfoRepository(
                    dataSource = dataSource
                )
                val viewModel: WalletInfoViewModel =
                    viewModel(
                        factory =
                            WalletInfoViewModelFactory(
                                repository = repository
                            )
                    )
                WalletInfoScreen(
                    walletId = walletId,
                    viewModel = viewModel,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
  SplashScreen()
}