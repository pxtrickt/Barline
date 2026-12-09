package com.example.barline

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.barline.auth.AuthViewModel
import com.example.barline.auth.CreateAccount
import com.example.barline.auth.LoginScreen
import com.example.barline.auth.WelcomeScreen
import com.example.barline.theme.BarlineTheme
import com.example.barline.pages.Homepage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BarlineTheme {
                val navController = rememberNavController()
                val vm: AuthViewModel = viewModel()

                NavHost(navController = navController, startDestination = "welcome") {
                    composable("welcome") {
                        WelcomeScreen(
                            onCreateAccountClick = {
                                vm.clearError()
                                navController.navigate("create_account")
                            },
                            onLoginClick = {
                                vm.clearError()
                                navController.navigate("login")
                            }
                        )
                    }
                    composable("login") {
                        LoginScreen(
                            email = vm.email,
                            password = vm.password,
                            isLoading = vm.isLoading,
                            errorMessage = vm.errorMessage,
                            onEmailChange = vm::onEmailChange,
                            onPasswordChange = vm::onPasswordChange,
                            onSignInClick = {
                                vm.clearError()
                                vm.signIn {
                                    navController.navigate("home") {
                                        popUpTo("welcome") { inclusive = true }
                                    }
                                }
                            }
                        )
                    }
                    composable("create_account") {
                        CreateAccount(
                            email = vm.email,
                            password = vm.password,
                            name = vm.name,
                            grade = vm.grade,
                            instrument = vm.instrument,
                            isLoading = vm.isLoading,
                            errorMessage = vm.errorMessage,
                            onEmailChange = vm::onEmailChange,
                            onPasswordChange = vm::onPasswordChange,
                            onNameChange = vm::onNameChange,
                            onGradeChange = vm::onGradeChange,
                            onInstrumentChange = vm::onInstrumentChange,
                            onCreateAccountClick = {
                                vm.clearError()
                                vm.createAccount {
                                    navController.navigate("home") {
                                        popUpTo("welcome") { inclusive = true }
                                    }
                                }
                            }
                        )
                    }
                    composable(route = "home") {
                        Homepage(
                            name = vm.name,
                            grade = vm.grade,
                            instrument = vm.instrument
                        )
                    }
                    composable(route = "metronome") {}
                }
            }
        }
    }
}
