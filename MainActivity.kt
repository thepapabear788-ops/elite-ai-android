package com.eliteai.app

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.fragment.app.FragmentActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101B33)
private val Blue = Color(0xFF527DFF)

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { EliteAIApp() }
    }
}

@Composable
fun EliteAIApp() {
    var prompt by remember { mutableStateOf("") }
    var mode by remember { mutableStateOf("Online") }
    var messages by remember {
        mutableStateOf(listOf("Elite AI: Hello. I'm ready to help you build, research, plan, and create."))
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Blue,
            background = Navy,
            surface = Color(0xFF1B2945)
        )
    ) {
        Scaffold(containerColor = Navy) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("ELITE AI", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("YOUR PERSONAL AI ASSISTANT", fontSize = 10.sp, color = Color.LightGray)
                    }
                    Surface(color = Color(0xFF20365E), shape = RoundedCornerShape(20.dp)) {
                        Text("PREVIEW", modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                            color = Color(0xFFBFD0FF), fontSize = 10.sp)
                    }
                }

                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1B2945))) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("INTELLIGENCE ENGINE", color = Color.LightGray, fontSize = 11.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("Online", "Offline").forEach { option ->
                                FilterChip(
                                    selected = mode == option,
                                    onClick = { mode = option },
                                    label = { Text(option) }
                                )
                            }
                        }
                        Text(
                            if (mode == "Offline") "Offline model: not installed yet"
                            else "Online connection: not configured yet",
                            color = Color(0xFFCFD8EA), fontSize = 12.sp
                        )
                    }
                }

                Text("CONVERSATION", color = Color.LightGray, fontSize = 11.sp)
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(messages) { message ->
                        Surface(color = Color(0xFF1B2945), shape = RoundedCornerShape(14.dp)) {
                            Text(message, modifier = Modifier.fillMaxWidth().padding(14.dp),
                                color = Color.White, fontSize = 14.sp)
                        }
                    }
                }

                OutlinedTextField(
                    value = prompt,
                    onValueChange = { prompt = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Ask Elite AI…") },
                    minLines = 1,
                    maxLines = 4
                )
                Button(
                    onClick = {
                        if (prompt.isNotBlank()) {
                            messages = messages + "You: $prompt" +
                                "Elite AI: The chat interface is ready. Connect an AI engine in the next development stage."
                            prompt = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Send message") }

                Text(
                    "Development preview • Secure login, live AI, voice, and offline model are not enabled yet.",
                    color = Color(0xFF9EABC3), fontSize = 10.sp
                )
            }
        }
    }
}
