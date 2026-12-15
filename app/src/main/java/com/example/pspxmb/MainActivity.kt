
package com.example.pspxmb

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PspXmbScreen() }
    }
}

@Composable
fun PspXmbScreen() {
    var selectedTab by remember { mutableStateOf("Game") }
    var selectedFile by remember { mutableStateOf<Uri?>(null) }
    var fileName by remember { mutableStateOf("No game selected") }

    val picker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            selectedFile = uri
            fileName = uri.lastPathSegment ?: "Game selected"
        }
    }

    val categories = listOf(
        "Users", "Settings", "Photo", "Music",
        "Video", "Game", "Network"
    )

    Box(
        Modifier.fillMaxSize().background(
            Brush.verticalGradient(
                listOf(
                    Color(0xFF4D9BD9),
                    Color(0xFF174B9B),
                    Color(0xFF06132F)
                )
            )
        )
    ) {
        Column(
            Modifier.fillMaxSize().padding(vertical = 36.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                items(categories) { category ->
                    Text(
                        category,
                        color = Color.White,
                        fontSize = 18.sp,
                        modifier = Modifier.clickable {
                            selectedTab = category
                        }.padding(8.dp)
                    )
                }
            }

            Column(
                Modifier.fillMaxWidth().padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth().clickable {
                        if (selectedTab == "Game") {
                            picker.launch(arrayOf("*/*"))
                        }
                    },
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.18f)
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        if (selectedTab == "Game")
                            "Select Game File (ISO / CSO / PBP)"
                        else "$selectedTab Menu",
                        color = Color.White,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(18.dp)
                    )
                }

                Text(fileName, color = Color.White)
                Text("PSP XMB • Android", color = Color.White.copy(alpha = 0.7f))
            }
        }
    }
}
