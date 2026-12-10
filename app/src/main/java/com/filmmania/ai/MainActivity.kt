package com.filmmania.ai

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FilmManiaApp(this)
        }
    }
}

fun downloadVideo(context: Context, link: String) {
    try {
        val uri = Uri.parse(link.trim())

        if (uri.scheme != "https" || uri.host.isNullOrBlank()) {
            Toast.makeText(
                context,
                "Введите прямую HTTPS-ссылку на видео",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        val fileName = "FilmMania_${System.currentTimeMillis()}.mp4"

        val request = DownloadManager.Request(uri)
            .setTitle("FilmMania AI")
            .setDescription("Скачивание видео")
            .setNotificationVisibility(
                DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED
            )
            .setDestinationInExternalPublicDir(
                Environment.DIRECTORY_DOWNLOADS,
                fileName
            )
            .setAllowedOverMetered(true)
            .setAllowedOverRoaming(false)

        val manager = context.getSystemService(
            Context.DOWNLOAD_SERVICE
        ) as DownloadManager

        manager.enqueue(request)

        Toast.makeText(
            context,
            "Скачивание началось!",
            Toast.LENGTH_LONG
        ).show()

    } catch (e: Exception) {
        Toast.makeText(
            context,
            "Ошибка: ${e.message}",
            Toast.LENGTH_LONG
        ).show()
    }
}

@Composable
fun FilmManiaApp(context: Context) {
    var videoUrl by remember { mutableStateOf("") }

    val background = Color(0xFF101014)
    val red = Color(0xFFFF3030)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(35.dp))

            Text(
                "FILMMANIA",
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                "AI VIDEO STUDIO",
                color = red,
                fontSize = 13.sp
            )

            Spacer(Modifier.height(40.dp))

            Text(
                "Создай свой лучший ролик",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            OutlinedTextField(
                value = videoUrl,
                onValueChange = { videoUrl = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Вставь прямую ссылку на видео")
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(Modifier.height(18.dp))

            Button(
                onClick = {
                    downloadVideo(context, videoUrl)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = red
                ),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    "СКАЧАТЬ ВИДЕО",
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(30.dp))

            Text(
                "НАСТРОЙКИ ВИДЕО",
                color = red,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(15.dp))

            SettingItem("Формат", "9:16")
            SettingItem("Качество", "1080p")
            SettingItem("Частота кадров", "60 FPS")
            SettingItem("Длительность", "До 5 минут")

            Spacer(Modifier.weight(1f))

            Text(
                "FILMMANIA AI • VERSION 1.0",
                color = Color.Gray,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun SettingItem(name: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(name, color = Color.LightGray)
        Text(
            value,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}
