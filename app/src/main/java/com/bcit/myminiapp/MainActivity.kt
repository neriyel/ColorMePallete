package com.bcit.myminiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.bcit.myminiapp.colorapidata.ColorSchemeRepository
import com.bcit.myminiapp.colorapidata.ColorSchemeState
import com.bcit.myminiapp.colorapidata.client
import com.bcit.myminiapp.ui.theme.MyMiniAppTheme
import com.bcit.myminiapp.userdata.LocalUserSession
import com.bcit.myminiapp.userdata.MyDatabase
import com.bcit.myminiapp.userdata.UserRepository
import com.bcit.myminiapp.userdata.UserSessionManager
import com.bcit.myminiapp.userdata.UsersState
import com.bcit.myminiapp.navcontent.DrawerContent
import com.bcit.myminiapp.navcontent.MyBottomNav
import com.bcit.myminiapp.navcontent.MyTopBar

class MainActivity : ComponentActivity() {

    // Database setup & User repository setup (done outside of oncreate)
    private val db by lazy { MyDatabase.getDatabase(applicationContext) }
    private val userRepo by lazy { UserRepository(db.userDao()) }

    // ColorAPI repo and state setup
    val colorSchemeRepo by lazy { ColorSchemeRepository(client) }

    // User session manager
    private val userSessionManager by lazy { UserSessionManager() }

    /**
     * Note on CompositionLocalProvider: The LocalUserSession value is scoped to the composition
     * tree and is available to all composable functions that are descendants of the CLP
     *
     * Note on LocalUserSession:  LocalUserSession is a CompositionLocal key that requires a value
     * to be provided. The value provided itc is an instance of userSessionManager.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyMiniAppTheme {
                // Pass the user session to all composables
                CompositionLocalProvider(LocalUserSession provides userSessionManager) {
                    MainScreen(userRepo, colorSchemeRepo)
                }
            }
        }
    }

    @Composable
    fun MainScreen(userRepo: UserRepository, colorSchemeRepo: ColorSchemeRepository) {

        val coroutineScope = rememberCoroutineScope()
        val usersState = remember { UsersState(userRepo, coroutineScope) }
        val colorSchemeState = remember { ColorSchemeState(colorSchemeRepo) }

        val navController = rememberNavController()
        val drawerState = rememberDrawerState(DrawerValue.Closed) // Controls drawer state

        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination // TODO

        ModalNavigationDrawer(
            drawerContent = {
                DrawerContent(
                    drawerState = drawerState,
                    coroutineScope = coroutineScope,
                    navController = navController
                )
            },
            drawerState = drawerState,
            gesturesEnabled = true, // Enable swipe to open if desired
            scrimColor = Color.Black.copy(alpha = 0.3f) // Background dim effect when open
        ) {
            Scaffold (
                topBar = {
                    MyTopBar(
                        drawerState = drawerState,
                        coroutineScope = coroutineScope
                    ) },
                bottomBar = { MyBottomNav(navController) }
            ) { padding ->
                // Main Navigation
                NavHost(
                    navController,
                    startDestination = "home",
                    modifier = Modifier.padding(padding)
                ) {
                    // Destination 1: Home
                    composable("home") {
                        Home(usersState, colorSchemeState, coroutineScope)
                    }

                    // Destination 2: Color Scheme Generator
                    composable("colorSchemeGenerator") {
                        ColorPickerScreen(usersState, colorSchemeState)
                    }

                    // Destination 3: Color pallet explained
                    composable("colorGuide") {
                        ColorSchemeInfoPage()
                    }

                    // Note: we pass navController to Signup and Login Screens because they have buttons that redirect
                    // Destination 4: Signup Screen
                    composable("signup") {
                        SignupScreen(navController, usersState, coroutineScope) // Coroutine for dealing with delayed popup
                    }

                    // Destination 5: Login Screen
                    composable("login") {
                        LoginScreen(navController, usersState)
                    }
                }
            }
        }
    }
}

