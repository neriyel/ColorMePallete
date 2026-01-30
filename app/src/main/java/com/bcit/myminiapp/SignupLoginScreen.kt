package com.bcit.myminiapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.bcit.myminiapp.userdata.LocalUser
import com.bcit.myminiapp.userdata.LocalUserSession
import com.bcit.myminiapp.userdata.UserRepository
import com.bcit.myminiapp.userdata.UsersState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@Composable
fun LoginScreen(
        navController: NavController,
        usersState: UsersState
) {
    // Set up stateholders and LocalUserSession
    val loginState = remember { LoginState() }
    val userSession = LocalUserSession.current

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        Text("Login", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        MyText2(
            loginState.email,
            loginState.onEmailChanged,
            invalid = loginState.invalidEmail,
            label = "Email"
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // CREATE ACCOUNT (redirect)
            TextButton(
                onClick = { navController.navigate("signup") }
            ) {
                Text("Create Account")
            }

            // LOGIN
            Button(
                onClick = {
                    // Attempt to find user by email using IO dispatcher
                    val user = usersState.findUserByEmail(loginState.email)

                    if (user != null) {
                        // Log in the user
                        userSession.loginUser(user)
                        loginState.updateLoginError(false)
                        // Navigate to home screen
                        navController.navigate("home")
                    } else {
                        // Show error
                        loginState.updateLoginError(true)
                    }
                }
            ) {
                Text("Login")
            }
        }
        // WARNING: NO EMAIL FOUND
        Spacer(modifier = Modifier.height(8.dp))
        if (loginState.loginError) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFEBEE), shape = RoundedCornerShape(4.dp))
                    .padding(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = "Warning",
                        tint = Color.Red,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "User not found. Please check your email or create a new account.",
                        color = Color(0xFFD32F2F),
                        fontSize = 14.sp
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }


    }
}


@Composable
fun SignupScreen(
    navController: NavController,
    usersState: UsersState,
    coroutineScope: CoroutineScope
) {
    val signupState = remember { SignupState() }
    val loginState = remember { LoginState() } // TODO useless doesnt work
    val userSession = LocalUserSession.current
    val showSuccessPopup = remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        Text("Sign Up", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        MyText2(
            signupState.name,
            signupState.onNameChanged,
            label = "Username"
        )

        Spacer(modifier = Modifier.height(8.dp))

        MyText2(
            signupState.email,
            signupState.onEmailChanged,
            invalid = signupState.invalidEmail,
            label = "Email"
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Automatic login button
        Button(
            onClick = {
                val newUser = LocalUser(
                    userName = signupState.name,
                    email = signupState.email,
                    favSchemes = null // TODO is there an automatic way to do this
                )

                // Add user to database
                usersState.add(newUser)

                // DO NOT AUTOLOGIN. Redirect to Login Screen
                // Show successpop up for 6 seconds
                showSuccessPopup.value = true
                // Start countdown to redirect
                coroutineScope.launch {
                    delay(6000)
                    showSuccessPopup.value = false
                    navController.navigate("login")
                }
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Complete Signup")
        }
    }

    // Success popup
    if (showSuccessPopup.value) {
        AlertDialog(
            onDismissRequest = {
                // If they dismiss manually, still navigate to login
                showSuccessPopup.value = false
                navController.navigate("login")
            },
            title = { Text("Sign Up Successful!") },
            text = {
                Column {
                    Text("Your account has been created successfully.")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("You will be redirected to the login page in a few seconds...")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Please log in with your new account information.")
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSuccessPopup.value = false
                        navController.navigate("login")
                    }
                ) {
                    Text("Login Now")
                }
            }
        )
    }
}