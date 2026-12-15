package com.example.pspxmb

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            XmbHome()
        }
    }
}

@Composable
fun XmbHome() {
    val context = LocalContext.current

    var selectedCategory by remember { mutableStateOf("Game") }
    var selectedGameUri by remember { mutableStateOf<Uri?>(null) }
    var selectedGameName by remember { mutableStateOf("No game selected") }

    val gamePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            selectedGameUri = uri
            selectedGameName = getFileName(context, uri)
        }
    }

    val categories = listOf(
        "Users",
        "Settings",
        "Photo",
        "Music",
        "Video",
        "Game",
        "Network"
    )

    val icons = listOf(
        "👤",
        "⚙",
        "📷",
        "♫",
        "▶",
        "🎮",
        "🌐"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0879C9),
                        Color(0xFF004A91),
                        Color(0xFF001D50)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            // PSP-style top status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "PSP",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "12:00",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // XMB category bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(75.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                categories.forEachIndexed { index, category ->

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clickable {
                                selectedCategory = category
                            }
                            .padding(5.dp)
                    ) {
                        Text(
                            text = icons[index],
                            fontSize = if (selectedCategory == category) {
                                35.sp
                            } else {
                                27.sp
                            },
                            color = Color.White
                        )

                        if (selectedCategory == category) {
                            Text(
                                text = category,
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(35.dp))

            // Selected category screen
            Text(
                text = selectedCategory,
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Light
            )

            Spacer(modifier = Modifier.height(22.dp))

            when (selectedCategory) {

                "Game" -> {
                    XmbItem(
                        title = "Memory Stick",
                        subtitle = "Browse your PSP games"
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                gamePicker.launch(
                                    arrayOf(
                                        "application/octet-stream",
                                        "*/*"
                                    )
                                )
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0x55FFFFFF)
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {
                            Text(
                                text = "📁  Browse ISO / CSO",
                                color = Color.White,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Medium
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = selectedGameName,
                                color = Color.White.copy(alpha = 0.85f),
                                fontSize = 14.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    if (selectedGameUri != null) {
                        Button(
                            onClick = {
                                launchGame(
                                    context,
                                    selectedGameUri!!
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Open Selected Game")
                        }
                    }
                }

                "Settings" -> {
                    XmbItem("System Settings", "Configure your app")
                    XmbItem("Theme", "PSP blue theme")
                    XmbItem("About", "PSP XMB Prototype")
                }

                "Photo" -> {
                    XmbItem("Photo Viewer", "Coming soon")
                }

                "Music" -> {
                    XmbItem("Music Player", "Coming soon")
                }

                "Video" -> {
                    XmbItem("Video Player", "Coming soon")
                }

                "Network" -> {
                    XmbItem("Internet Browser", "Coming soon")
                }

                "Users" -> {
                    XmbItem("User 1", "Local profile")
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "PSP-3000 XMB • Android Prototype",
                modifier = Modifier.fillMaxWidth(),
                color = Color.White.copy(alpha = 0.65f),
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun XmbItem(
    title: String,
    subtitle: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0x44FFFFFF)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = subtitle,
                color = Color.White.copy(alpha = 0.75f),
                fontSize = 13.sp
            )
        }
    }
}

fun getFileName(
    context: Context,
    uri: Uri
): String {
    var name = "Selected game"

    val cursor = context.contentResolver.query(
        uri,
        null,
        null,
        null,
        null
    )

    cursor?.use {
        if (it.moveToFirst()) {
            val nameIndex =
                it.getColumnIndex(OpenableColumns.DISPLAY_NAME)

            if (nameIndex >= 0) {
                name = it.getString(nameIndex)
            }
        }
    }

    return name
}

fun launchGame(
    context: Context,
    uri: Uri
) {
    val intent = Intent(Intent.ACTION_VIEW).apply {
        setDataAndType(
            uri,
            "application/octet-stream"
        )

        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }

    try {
        context.startActivity(
            Intent.createChooser(
                intent,
                "Open PSP Game"
            )
        )
    } catch (e: Exception) {
        // No compatible emulator was found.
    }
} 