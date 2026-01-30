package com.bcit.myminiapp

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bcit.myminiapp.colorapidata.ColorScheme
import com.bcit.myminiapp.colorapidata.ColorSchemeRepository
import com.bcit.myminiapp.colorapidata.ColorSchemeState
import com.bcit.myminiapp.colorapidata.client
import com.bcit.myminiapp.userdata.LocalUserSession
import com.bcit.myminiapp.userdata.UserRepository
import com.bcit.myminiapp.userdata.UsersState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun Home(usersState: UsersState, colorSchemeState: ColorSchemeState, coroutineScope: CoroutineScope) {
    val userSession = LocalUserSession.current
    val currentUser by userSession.currentUser
    val currentUsername = currentUser?.userName
    val currentUserId = currentUser?.uid
    val favSchemes by usersState.favoriteSchemes

    // Automatically refresh when currentUserId changes
    LaunchedEffect(currentUserId) {
        usersState.refreshFavoritesForUser(currentUserId)
    }


    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            // Welcome message if user is logged in
            if (currentUser != null) {
                Text(
                    text = "Welcome, ${currentUsername}!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Your favourite color schemes below: ",
                    fontSize = 16.sp
                )
            } else {
                Text(
                    text = "Welcome Guest!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Login or Signup to save your favourite color schemes ...",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // FAVOURITE COLOR SCHEMES
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                items(favSchemes) { scheme ->
                    val colors = colorSchemeState.extractColorsFromScheme(scheme)
                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                    ) {
                        items(colors) { color ->
                            RenderColorItem(color)
                        }
                    }
                }
            }
        }
    }
}