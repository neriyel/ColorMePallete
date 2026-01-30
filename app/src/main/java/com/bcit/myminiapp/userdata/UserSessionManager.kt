// File: userdata/UserSessionManager.kt
package com.bcit.myminiapp.userdata

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.compositionLocalOf
import com.bcit.myminiapp.colorapidata.ColorScheme

/**
 * Manages the user session state throughout the app
 */
class UserSessionManager {
    // Store the current logged-in user
    val currentUser = mutableStateOf<LocalUser?>(null)

    // Login a user
    fun loginUser(user: LocalUser) {
        currentUser.value = user
    }

    // Logout the current user
    fun logoutUser() {
        currentUser.value = null
    }
}

// Composition Local to provide access to UserSessionManager throughout the app
val LocalUserSession = compositionLocalOf { UserSessionManager() }