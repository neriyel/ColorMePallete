package com.bcit.myminiapp.navcontent

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.bcit.myminiapp.userdata.LocalUserSession
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun DrawerContent(
    drawerState: DrawerState,
    coroutineScope: CoroutineScope,
    navController: NavController
) {
    val userSession = LocalUserSession.current
    val currentUser = userSession.currentUser.value

    ModalDrawerSheet(
        drawerContainerColor = Color.White
    ) {
        // CLOSE BUTTON
        IconButton(
            onClick = {
                coroutineScope.launch {
                    drawerState.close()
                }
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Icon(Icons.Default.Close, contentDescription = "Close Drawer")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // USER INFO (if session exists)
        if (currentUser != null) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Logged in as:",
                    fontSize = 14.sp
                )
                Text(
                    text = "${currentUser.userName}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${currentUser.email}",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))
        }

        /**
         * NAVIGATION OPTIONS BELOW
         *      1. Home
         *      2. Signup (if not logged in)
         *      3. Logout (if logged in)
         */
        Button(
            onClick = {
                coroutineScope.launch {
                    drawerState.close()
                    navController.navigate("home")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Icon(Icons.Default.Home, contentDescription = null)
            Spacer(modifier = Modifier.padding(4.dp))
            Text("Home")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Show Signup & Login button only if not logged in
        if (currentUser == null) {
            // SIGNUP
            Button(
                onClick = {
                    coroutineScope.launch {
                        drawerState.close()
                        navController.navigate("signup")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Icon(Icons.Default.Person, contentDescription = null)
                Spacer(modifier = Modifier.padding(4.dp))
                Text("Sign Up")
            }
            // LOGIN
            Button(
                onClick = {
                    coroutineScope.launch {
                        drawerState.close()
                        navController.navigate("login")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Icon(Icons.Default.Person, contentDescription = null)
                Spacer(modifier = Modifier.padding(4.dp))
                Text("Login")
            }
        } else {
            // LOGOUT
            Button(
                onClick = {
                    coroutineScope.launch {
                        // Logout the user
                        userSession.logoutUser()

                        // Close drawer and navigate to home
                        drawerState.close()
                        navController.navigate("home")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Icon(Icons.Default.Delete, contentDescription = null)
                Spacer(modifier = Modifier.padding(4.dp))
                Text("Logout")
            }
        }
    }
}