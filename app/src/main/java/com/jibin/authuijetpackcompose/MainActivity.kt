package com.jibin.authuijetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.jibin.authuijetpackcompose.presentation.navigation.AuthNavigation
import com.jibin.authuijetpackcompose.ui.theme.JetpackComposeAuthUITheme

/**
 * Main activity for the authentication flow
 * Sets up the app theme and navigation structure
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JetpackComposeAuthUITheme {
                // Initialize authentication navigation flow
                AuthNavigation()
            }
        }
    }
}