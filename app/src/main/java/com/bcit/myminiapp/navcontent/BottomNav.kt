package com.bcit.myminiapp.navcontent

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import com.bcit.myminiapp.R

/**
 * Represents each button on the NavBar (only needs to contain data)
 * @param icon: An Int (I've uploaded SVG files as `Vector Drawables` which are stored in memory as an Int ID)
 */
data class NavItem(val icon: Int, val route: String)

@Composable
fun MyBottomNav(navController: NavController) {

    // Create List of NavItems (icons for navbar)
    val navItems = listOf(
        NavItem(R.drawable.home, "home"),
        NavItem(R.drawable.colorguide, "colorSchemeGenerator"),
        NavItem(R.drawable.info, "colorGuide")
    )


    NavigationBar {
        // Get a reference to the back stack entry
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        //  Get current route
        val currentRoute = navBackStackEntry?.destination?.route // Nullable

        // Add our items (each one is a navbar 'item')
        navItems.forEach {
            NavigationBarItem(
                selected = currentRoute == it.route, // eg: if in home page, animate home icon
                onClick = {
                    navController.navigate(it.route)
                },
                icon = {
                    Icon(painter = painterResource(id = it.icon),
                        contentDescription = null,
                        modifier = Modifier.size(50.dp)) // Adjust icon size here
                }
            )
        }
    }
}