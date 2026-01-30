package com.bcit.myminiapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue


/**
 * UI logic stateholder.
 */
class SignupState {

    // Error when using remember because SignupState is NOT a composable, and it shouldnt be
    // No composable dependency should be in here
    var name by mutableStateOf("")
    val onNameChanged: (String) -> Unit = {
        name = it
    }


    // MyText()
    var email by mutableStateOf("")
    val onEmailChanged: (String) -> Unit = {
        email = it
        invalidEmail = !email.contains("@") // UI logic (dont put in composable)
    }
    var invalidEmail = false
}

class LoginState {
    var email by mutableStateOf("")
    var invalidEmail by mutableStateOf(false)
    var loginError by mutableStateOf(false)

    val onEmailChanged: (String) -> Unit = { newEmail ->
        email = newEmail
        // Basic email validation
        invalidEmail = !isValidEmail(newEmail) && newEmail.isNotEmpty()
    }

    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun updateLoginError(error: Boolean) {
        loginError = error
    }
}