package com.ifpr.wearostemplate.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.wear.compose.navigation.SwipeDismissableNavHost
import androidx.wear.compose.navigation.composable
import androidx.wear.compose.navigation.rememberSwipeDismissableNavController
import com.ifpr.wearostemplate.presentation.theme.WearOSTemplateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setTheme(android.R.style.Theme_DeviceDefault)

        setContent {
            WearOSTemplateTheme {
                // Cria o controlador de navegação que entende o gesto de arrastar para voltar
                val navController = rememberSwipeDismissableNavController()

                // Define as telas e a tela inicial (startDestination)
                // Define as telas e a tela inicial (startDestination)
                SwipeDismissableNavHost(
                    navController = navController,
                    startDestination = "home"
                ) {
                    // Rota 1: Tela Inicial
                    composable("home") {
                        HomeScreen(
                            onStartClick = { navController.navigate("run") },
                            onProfileClick = { navController.navigate("profile") }
                        )
                    }

                    // Rota 2: Tela de Corrida
                    composable("run") {
                        RunScreen()
                    }

                    // Rota 3: Tela de Perfil
                    composable("profile") {
                        ProfileScreen()
                    }
                }
            }
        }
    }
}