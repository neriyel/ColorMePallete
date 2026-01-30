package com.bcit.myminiapp.navcontent


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopBar(
    drawerState: DrawerState,
    coroutineScope: CoroutineScope
) {
    TopAppBar(
        title = { Text("ColorCue") },
        actions = {
            // Button to open the drawer
            IconButton(
                onClick = {
                    coroutineScope.launch {
                        drawerState.open()
                    }
                }
            ) {
                Icon(Icons.Default.Menu, contentDescription = "Open Menu")
            }
        }
    )
}