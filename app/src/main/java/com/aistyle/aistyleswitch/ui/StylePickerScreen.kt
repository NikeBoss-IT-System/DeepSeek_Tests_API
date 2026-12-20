package com.aistyle.aistyleswitch.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aistyle.aistyleswitch.ThemeCatalog

@Composable
fun StylePickerScreen(
    detectedName: String,
    onPick: (String) -> Unit,
    onCreateCustom: (String, Int, Int) -> Unit
) {
    var showCustom by remember { mutableStateOf(false) }
    var customName by remember { mutableStateOf("") }
    var c1 by remember { mutableStateOf("4D6BFE") }
    var c2 by remember { mutableStateOf("00D4FF") }

    if (showCustom) {
        Box(
            Modifier.fillMaxSize().background(Color(0xFF05070D)),
            contentAlignment = Alignment.Center
        ) {
            Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Создать свой стиль", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(customName, { customName = it }, label = { Text("Название") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(c1, { c1 = it.take(6) }, label = { Text("Цвет 1 (HEX)") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(c2, { c2 = it.take(6) }, label = { Text("Цвет 2 (HEX)") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(16.dp))
                Row {
                    TextButton(onClick = { showCustom = false }) { Text("Назад") }
                    Spacer(Modifier.width(12.dp))
                    Button(onClick = {
                        val v1 = c1.toLongOrNull(16)?.let { (0xFF000000 or it).toInt() } ?: 0xFF4D6BFE.toInt()
                        val v2 = c2.toLongOrNull(16)?.let { (0xFF000000 or it).toInt() } ?: 0xFF00D4FF.toInt()
                        onCreateCustom(customName.ifBlank { "Custom" }, v1, v2)
                    }) { Text("Готово") }
                }
            }
        }
        return
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(Color(0xFF05070D))
            .padding(16.dp)
    ) {
        Text(
            "Провайдер: $detectedName",
            color = Color(0xFF7C93FF),
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            "У этого провайдера нет фирменного стиля — выберите пресет или создайте свой.",
            color = Color(0xFF9AA6C4),
            fontSize = 13.sp
        )
        Spacer(Modifier.height(16.dp))

        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(ThemeCatalog.presets) { preset ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(Brush.horizontalGradient(listOf(preset.primary.copy(alpha = .35f), preset.secondary.copy(alpha = .2f))))
                        .border(1.dp, preset.primary.copy(alpha = .6f), RoundedCornerShape(14.dp))
                        .clickable { onPick(preset.id) }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        Modifier
                            .size(28.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Brush.linearGradient(listOf(preset.primary, preset.secondary)))
                    )
                    Spacer(Modifier.width(14.dp))
                    Text(preset.title, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Medium)
                }
            }
            item {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0xFF141A2A))
                        .clickable { showCustom = true }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("＋ Создать свой стиль", color = Color(0xFF7C93FF), fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun LoadingPulse(color: Color) {
    Box(Modifier.fillMaxSize().background(Color(0xFF03060E)), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = color)
    }
}
