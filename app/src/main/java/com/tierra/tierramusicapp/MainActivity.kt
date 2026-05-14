package com.tierra.tierramusicapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.tierra.tierramusicapp.navigation.NavGraph
import com.tierra.tierramusicapp.ui.theme.AppBackground
import com.tierra.tierramusicapp.ui.theme.TierraMusicAppTheme
import com.tierra.tierramusicapp.viewmodel.PlayerViewModel

/**
 * Single-activity entry point.
 * PlayerViewModel is created here so it survives across navigation destinations.
 */
class MainActivity : ComponentActivity() {

    // Activity-scoped player ViewModel — shared across all screens
    private val playerViewModel: PlayerViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TierraMusicAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color    = AppBackground
                ) {
                    NavGraph(playerViewModel = playerViewModel)
                }
            }
        }
    }
}
