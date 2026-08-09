package com.example.walletapp.ui.navigation

/**
* Created by Fathima Shifna K on 07/08/2026.
*/
sealed class Screen(
    val route: String
){
    data object SplashScreen: Screen("splash_screen")
    data object LoginScreen: Screen("login_screen")
    data object WalletDashboardScreen: Screen("dashboard_screen")
    data object WalletInfoScreen: Screen("item_info_screen/{walletId}"){
        fun createRoute(walletId: String): String {
            return "item_info_screen/$walletId"
        }
    }
}

