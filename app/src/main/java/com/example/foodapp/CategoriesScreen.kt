package com.example.foodapp

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// بيانات الصنف الواحد
data class Category(
    val image: String,
    val name: String,
    val description: String,
    val count: Int,
    val cartNote: String = ""
)

val categories = listOf(
    Category("🐟", "Fish Foods", "Start from 15 SR", 200),
    Category("🍒", "Vegetables", "Start from 15 SR", 150),
    Category("🍎", "Meat", "Start from 15 SR", 70, "1 item on the cart"),
    Category("🐟", "Fish Foods", "Start from 15 SR", 200)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen() {
    Scaffold(
        containerColor = Color(0xFFF5F5F5),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Categories") },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.ShoppingCart, contentDescription = "Cart")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Green,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(categories) { category ->
                CategoryCard(category)
            }
        }
    }
}

@Composable
fun CategoryCard(category: Category) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // اليسار: الصورة والاسم والوصف
            Column(modifier = Modifier.weight(1f)) {
                Text(category.image, fontSize = 56.sp)
                Text(category.name, color = Green, fontSize = 18.sp)
                Text(category.description, color = Color.Gray, fontSize = 12.sp)
            }
            // اليمين: عدد العناصر
            Column(horizontalAlignment = Alignment.End) {
                Text("more than", color = Color.Gray, fontSize = 12.sp)
                Text("${category.count} items", color = Green, fontSize = 20.sp)
                if (category.cartNote.isNotEmpty()) {
                    Spacer(Modifier.height(32.dp))
                    Text(category.cartNote, color = Color.Gray, fontSize = 11.sp)
                }
            }
        }
    }
}
