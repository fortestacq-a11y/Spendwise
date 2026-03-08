package com.spendwise.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.spendwise.app.ui.auth.*
import com.spendwise.app.ui.main.*
import com.spendwise.app.ui.settings.*

@Composable
fun SpendWiseNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.SIGN_IN) {

        // ── Auth ─────────────────────────────────────────────────────────────
        composable(Routes.SIGN_IN) {
            SignInScreen(
                onSignIn        = { navController.navigate(Routes.HOME) { popUpTo(Routes.SIGN_IN) { inclusive = true } } },
                onForgotPassword= { navController.navigate(Routes.FORGOT_PASSWORD) },
                onSignUp        = { navController.navigate(Routes.SIGN_UP) }
            )
        }
        composable(Routes.SIGN_UP) {
            SignUpScreen(
                onSignUp  = { navController.navigate(Routes.VERIFY_ACCOUNT) },
                onSignIn  = { navController.popBackStack() }
            )
        }
        composable(Routes.VERIFY_ACCOUNT) {
            VerifyAccountScreen(
                onVerify      = { navController.navigate(Routes.HOME) { popUpTo(Routes.SIGN_IN) { inclusive = true } } },
                onChangeEmail = { navController.popBackStack() }
            )
        }
        composable(Routes.FORGOT_PASSWORD) {
            ForgotPasswordScreen(
                onSendOtp = { navController.navigate(Routes.VERIFY_OTP) },
                onSignIn  = { navController.popBackStack() }
            )
        }
        composable(Routes.VERIFY_OTP) {
            VerifyOTPScreen(
                onVerify = { navController.navigate(Routes.RESET_PASSWORD) },
                onSignIn = { navController.navigate(Routes.SIGN_IN) { popUpTo(Routes.SIGN_IN) { inclusive = true } } }
            )
        }
        composable(Routes.RESET_PASSWORD) {
            ResetPasswordScreen(
                onSave   = { navController.navigate(Routes.SIGN_IN) { popUpTo(Routes.SIGN_IN) { inclusive = true } } },
                onSignIn = { navController.navigate(Routes.SIGN_IN) { popUpTo(Routes.SIGN_IN) { inclusive = true } } }
            )
        }

        // ── Main ─────────────────────────────────────────────────────────────
        composable(Routes.HOME) {
            HomeScreen(navController = navController)
        }
        composable(Routes.ADD_TRANSACTION) {
            AddTransactionScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.HISTORY) {
            HistoryScreen(
                navController = navController,
                onEditTransaction = { navController.navigate(Routes.EDIT_TRANSACTION) }
            )
        }
        composable(Routes.EDIT_TRANSACTION) {
            EditTransactionScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.EXPORT) {
            ExportScreen(navController = navController)
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(
                navController  = navController,
                onImportData   = { navController.navigate(Routes.IMPORT_DATA) },
                onCurrency     = { navController.navigate(Routes.CURRENCY) },
                onLanguage     = { navController.navigate(Routes.LANGUAGE) },
                onSwitchTheme  = { navController.navigate(Routes.SWITCH_THEME) },
                onLogOut       = { navController.navigate(Routes.SIGN_IN) { popUpTo(0) { inclusive = true } } }
            )
        }

        // ── Settings Sub-screens ──────────────────────────────────────────────
        composable(Routes.IMPORT_DATA) {
            ImportDataScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.LANGUAGE) {
            LanguageSelectionScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.CURRENCY) {
            CurrencySelectionScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.SWITCH_THEME) {
            SwitchThemeScreen(
                onBack            = { navController.popBackStack() },
                onColourSelection = { navController.navigate(Routes.COLOUR_SELECTION) },
                onSelectFont      = { navController.navigate(Routes.SELECT_FONT) }
            )
        }
        composable(Routes.COLOUR_SELECTION) {
            ColourSelectionScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.SELECT_FONT) {
            SelectFontScreen(onBack = { navController.popBackStack() })
        }
    }
}
