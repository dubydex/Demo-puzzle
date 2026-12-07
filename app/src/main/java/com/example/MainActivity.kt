package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.ui.screens.GameScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SettingsModalOverlay
import com.example.ui.theme.SunBlasterTheme

enum class AppScreen {
    HOME,
    GAME,
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
        )
        setContent {
            SunBlasterTheme {
                SunBlasterApp()
            }
        }
    }
}

@Composable
fun SunBlasterApp() {
    var currentScreen by rememberSaveable { mutableStateOf(AppScreen.HOME) }
    var showSettings by rememberSaveable { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        AnimatedContent(
            targetState = currentScreen,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label = "screen_transition",
        ) { screen ->
            when (screen) {
                AppScreen.HOME -> {
                    HomeScreen(
                        onOpenGame = {
                            currentScreen = AppScreen.GAME
                        },
                    )
                }

                AppScreen.GAME -> {
                    GameScreen(
                        onOpenSettings = {
                            showSettings = true
                        },
                        onNavigateHome = {
                            showSettings = false
                            currentScreen = AppScreen.HOME
                        },
                    )
                }
            }
        }

        AnimatedVisibility(
            visible = showSettings && currentScreen == AppScreen.GAME,
            enter = fadeIn(),
            exit = fadeOut(),
        ) {
            SettingsModalOverlay(
                onDismiss = { showSettings = false },
            )
        }
    }
}
