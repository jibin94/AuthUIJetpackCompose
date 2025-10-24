package com.jibin.authuijetpackcompose.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jibin.authuijetpackcompose.presentation.screens.login.LoginScreen
import com.jibin.authuijetpackcompose.presentation.screens.signup.SignupScreen
import com.jibin.authuijetpackcompose.presentation.screens.welcome.WelcomeScreen

/**
 * Navigation routes for the authentication flow
 */
object AuthRoutes {
    const val WELCOME = "welcome"
    const val LOGIN = "login"
    const val SIGNUP = "signup"
}

/**
 * Main navigation component for the authentication flow
 * Handles navigation between Welcome, Login, and Signup screens
 */
@Composable
fun AuthNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = AuthRoutes.WELCOME
    ) {
        composable(AuthRoutes.WELCOME) {
            WelcomeScreen(navController = navController)
        }
        
        composable(AuthRoutes.LOGIN) {
            LoginScreen(navController = navController)
        }
        
        composable(AuthRoutes.SIGNUP) {
            SignupScreen(navController = navController)
        }
    }
}