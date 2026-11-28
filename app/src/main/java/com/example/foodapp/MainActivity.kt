package com.example.foodapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// اللون الأساسي المستخدم في كل الشاشات
val Green = Color(0xFF008768)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // أيقونات شريط الحالة باللون الأبيض لأن الخلفية خضراء
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Green)) {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "splash") {

        composable("splash") {
            SplashScreen(onTimeout = {
                navController.navigate("signup") {
                    popUpTo("splash") { inclusive = true } // لا يرجع للـ Splash
                }
            })
        }

        composable("signup") {
            SignUpScreen(onSignUp = { navController.navigate("finish") })
        }

        composable("finish") {
            FinishSignUpScreen(onGetStart = {
                navController.navigate("categories") {
                    popUpTo("signup") { inclusive = true }
                }
            })
        }

        composable("categories") {
            CategoriesScreen()
        }
    }
}
