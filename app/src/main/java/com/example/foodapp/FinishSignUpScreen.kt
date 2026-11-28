package com.example.foodapp

import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FinishSignUpScreen(onGetStart: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Green)
            .drawBehind {
                // الدوائر الشفافة على اليسار
                val light = Color.White.copy(alpha = 0.2f)
                drawCircle(light, size.width * 0.12f, Offset(0f, size.height * 0.14f))
                drawCircle(light, size.width * 0.25f, Offset(0f, size.height * 0.53f))
            }
            .systemBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("SIGN UP", color = Color.White)

        Spacer(Modifier.height(48.dp))
        Text("Finish!", color = Color.White, fontSize = 40.sp)

        Spacer(Modifier.height(32.dp))
        Icon(
            imageVector = Icons.Filled.Check,
            contentDescription = "Done",
            tint = Color.White,
            modifier = Modifier.size(120.dp)
        )

        Spacer(Modifier.height(32.dp))
        Text(
            "You can start now\nbrowsing our app",
            color = Color.White,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(48.dp))
        Button(
            onClick = onGetStart,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Green
            )
        ) {
            Text("Get Start", fontSize = 16.sp)
        }
    }
}
