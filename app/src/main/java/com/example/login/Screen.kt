package com.example.login

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.firebase.ui.screen.SignIn
import com.example.firebase.ui.screen.SignUp

sealed class Screen(val rout: String) {
    object Home: Screen("home")
    object Signin: Screen("signin")
    object Signup: Screen("signup")
}

@Composable
fun Mynaavigation() {
    val navController = rememberNavController();
    NavHost(
        navController = navController,
        startDestination = Screen.Signin.rout
    ) {
        composable(Screen.Signin.rout) {
            SignIn(navController = navController)
        }
        composable(Screen.Home.rout) {
            HomeScreen(navController = navController)
        }
        composable(Screen.Signup.rout) {
            SignUp(navController = navController)

        }
    }
}