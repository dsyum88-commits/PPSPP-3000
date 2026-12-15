package com.example.pspxmb

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { XmbHome(onLaunch = { uri -> launchGame(uri) }) }
    }

    private fun launchGame(uri: Uri) {
        val viewIntent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/octet-stream")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        try {
            startActivity(viewIntent)
        } catch (_: Exception) {
            // The selected file remains shown in the XMB. A PPSSPP integration is the next build stage.
        }
    }
}

@Composable
fun XmbHome(onLaunch: (Uri) -> Unit) {
    val categories = listOf("Users", "Settings", "Photo", "Music", "Video", "Game", "Network")
    var selected by remember { mutableIntStateOf(5) }
    var selectedGameUri by remember { mutableStateOf<Uri?>(null) }
    var selectedGameName by remember { mutableStateOf("Memory Stick") }
    var info by remember { mutableStateOf("Choose an ISO or CSO file to add it to this session.") }
    val filePicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            try { /* Persist read permission where the document provider permits it. */ }
            catch (_: Exception) { }
            selectedGameUri = uri
            selectedGameName = uri.lastPathSegment?.substringAfterLast('/') ?: "Selected PSP game"
            info = "Selected: $selectedGameName"
        }
    }
    Box(
        modifier = Modifier.fillMaxSize().background(
            Brush.verticalGradient(listOf(Color(0xFF72D0F5), Color(0xFF2876C5), Color(0xFF071B4D)))
        )
    ) {
        Column(Modifier.fillMaxSize().padding(top = 28.dp, bottom = 24.dp)) {
            Row(
                Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                categories.forEachIndexed { index, name ->
                    Column(
                        modifier = Modifier.width(88.dp).clickable { selected = index }.padding(horizontal = 3.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = when(name) {
                                "Users" -> "♟"; "Settings" -> "⚙"; "Photo" -> "▧"
                                "Music" -> "♫"; "Video" -> "▶"; "Game" -> "✦"; else -> "◎"
                            },
                            color = if(index == selected) Color.White else Color(0xFFD6ECFF),
                            fontSize = if(index == selected) 36.sp else 28.sp,
                            fontWeight = FontWeight.Light
                        )
                        Text(name, color = Color.White, fontSize = 12.sp)
                    }
                }
            }
            Spacer(Modifier.height(40.dp))
            Row(Modifier.fillMaxWidth().padding(start = 26.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("▣", color = Color.White, fontSize = 42.sp)
                Spacer(Modifier.width(18.dp))
                Column {
                    Text(categories.getOrElse(selected) { "Game" }, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Light)
                    Text("Memory Stick", color = Color.White.copy(alpha = .85f), fontSize = 14.sp)
                }
            }
            Spacer(Modifier.height(16.dp))
            Column(
                Modifier.fillMaxWidth().padding(start = 28.dp, end = 24.dp)
                    .background(Color(0x33203F85), RoundedCornerShape(12.dp)).padding(18.dp)
            ) {
                Text(selectedGameName, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Light)
                Spacer(Modifier.height(8.dp))
                Text(info, color = Color.White, fontSize = 14.sp)
                Spacer(Modifier.height(14.dp))
                Text("▣  Browse ISO / CSO", color = Color.White, fontSize = 16.sp,
                    modifier = Modifier.clickable { filePicker.launch(arrayOf("*/*")) }.padding(vertical = 8.dp))
                selectedGameUri?.let { uri ->
                    Text("▶  Open selected game", color = Color.White, fontSize = 16.sp,
                        modifier = Modifier.clickable { onLaunch(uri) }.padding(vertical = 8.dp))
                }
                Spacer(Modifier.height(8.dp))
                Text("Prototype: XMB UI + file selection. PPSSPP engine is not embedded yet.", color = Color(0xFFD6ECFF), fontSize = 11.sp)
            }
            Spacer(Modifier.weight(1f))
            Row(Modifier.fillMaxWidth().padding(horizontal = 22.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("△ Information", color = Color.White.copy(alpha = .9f), fontSize = 12.sp)
                Text("PSP-3000 XMB • prototype", color = Color.White.copy(alpha = .9f), fontSize = 12.sp)
            }
        }
    }
}
