package com.example.foodapp

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    // ينتظر ثانيتين ثم ينتقل للشاشة التالية
    LaunchedEffect(Unit) {
        delay(2000)
        onTimeout()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF0B8C78), Color(0xFF075E4E))))
    ) {
    // الغيوم والدوائر في الخلفية
    Canvas(modifier = Modifier.fillMaxSize()) {
        val light = Color.White.copy(alpha = 0.18f)
        val w = size.width
        val h = size.height
        fun cloud(x: Float, y: Float, r: Float) {
            drawCircle(light.copy(alpha = 0.25f), r, Offset(x, y))
            drawCircle(light.copy(alpha = 0.25f), r * 0.7f, Offset(x - r, y + r * 0.3f))
            drawCircle(light.copy(alpha = 0.25f), r * 0.7f, Offset(x + r, y + r * 0.3f))
        }
        cloud(w * 0.22f, h * 0.16f, w * 0.03f)
        cloud(w * 0.88f, h * 0.22f, w * 0.06f)
        cloud(w * 0.18f, h * 0.33f, w * 0.035f)
        drawCircle(light, w * 0.22f, Offset(0f, h * 0.95f))
        drawCircle(light, w * 0.045f, Offset(w * 0.57f, h * 0.75f))
    }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Logo App", color = Color.White, fontSize = 32.sp)
        Spacer(Modifier.height(8.dp))
        Text("Shop Food Delivery", color = Color.White, fontSize = 16.sp)
    }
    }
}
