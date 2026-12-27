package com.lorawed.whiteroulette

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

private val Night = Color(0xFF101114)
private val Panel = Color(0xFF1B1D22)
private val Gold = Color(0xFFD8B875)
private val Red = Color(0xFFB83B45)
private val BlackChip = Color(0xFF343840)
private val WhiteChip = Color(0xFFE9E6DF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RouletteApp() }
    }
}

private enum class BetColor(val title: String, val payout: Int, val tint: Color) {
    RED("КРАСНОЕ", 2, Red),
    WHITE("БЕЛОЕ", 14, WhiteChip),
    BLACK("ЧЁРНОЕ", 2, BlackChip)
}

@Composable
private fun RouletteApp() {
    var balance by remember { mutableIntStateOf(1_000) }
    var stake by remember { mutableIntStateOf(50) }
    var selected by remember { mutableStateOf(BetColor.RED) }
    var result by remember { mutableStateOf<BetColor?>(null) }
    var message by remember { mutableStateOf("Выбери цвет и сделай ставку") }

    fun spin() {
        if (stake <= 0 || stake > balance) return
        balance -= stake
        val roll = Random.nextInt(37)
        val outcome = when {
            roll == 0 -> BetColor.WHITE
            roll <= 18 -> BetColor.RED
            else -> BetColor.BLACK
        }
        result = outcome
        if (outcome == selected) {
            val prize = stake * selected.payout
            balance += prize
            message = "ПОБЕДА! Выпало ${outcome.title}. Возврат: $prize"
        } else {
            message = "Не повезло. Выпало ${outcome.title}"
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Night, surface = Panel, primary = Gold,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Column(
            modifier = Modifier.fillMaxSize().background(Night).padding(horizontal = 20.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("WHITE", color = Gold, fontSize = 12.sp, letterSpacing = 4.sp, fontWeight = FontWeight.Bold)
                    Text("ROULETTE", color = Color.White, fontSize = 24.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Black)
                }
                Text("DEMO CASINO", color = Color.Gray, fontSize = 10.sp, letterSpacing = 1.5.sp)
            }
            Spacer(Modifier.height(24.dp))
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(18.dp)) {
                    Text("ТВОЙ БАЛАНС", color = Color.Gray, fontSize = 11.sp, letterSpacing = 2.sp)
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text("%,d".format(balance), color = Gold, fontSize = 34.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(8.dp))
                        Text("фишек", color = Color.Gray, fontSize = 13.sp, modifier = Modifier.padding(bottom = 6.dp))
                    }
                }
            }
            Spacer(Modifier.height(22.dp))
            Text("СДЕЛАЙ СТАВКУ", color = Color.Gray, fontSize = 11.sp, letterSpacing = 2.sp)
            Spacer(Modifier.height(14.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BetColor.entries.forEach { color ->
                    val active = selected == color
                    Column(
                        modifier = Modifier.weight(1f).clip(RoundedCornerShape(14.dp))
                            .background(if (active) color.tint.copy(alpha = 0.18f) else Panel)
                            .border(if (active) 2.dp else 1.dp, if (active) Gold else Color.DarkGray, RoundedCornerShape(14.dp))
                            .clickable { selected = color }.padding(vertical = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(Modifier.size(34.dp).clip(CircleShape).background(color.tint)
                            .border(1.dp, Color.White.copy(alpha = 0.25f), CircleShape))
                        Spacer(Modifier.height(10.dp))
                        Text(color.title, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Text("x${color.payout}", color = Gold, fontSize = 12.sp)
                    }
                }
            }
            Spacer(Modifier.height(22.dp))
            Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("СУММА СТАВКИ", color = Color.Gray, fontSize = 11.sp, letterSpacing = 2.sp)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("$stake", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            listOf(10, 50, 100).forEach { amount ->
                                SuggestionChip(onClick = { stake = amount }, label = { Text("+$amount") },
                                    colors = SuggestionChipDefaults.suggestionChipColors(labelColor = if (stake == amount) Gold else Color.LightGray))
                            }
                        }
                    }
                    Slider(value = stake.toFloat(), onValueChange = { stake = it.toInt().coerceAtLeast(1) },
                        valueRange = 1f..1000f, colors = SliderDefaults.colors(thumbColor = Gold, activeTrackColor = Gold, inactiveTrackColor = Color.DarkGray))
                }
            }
            Spacer(Modifier.height(18.dp))
            Box(Modifier.size(112.dp).clip(CircleShape).background(result?.tint ?: Color(0xFF25282E))
                .border(4.dp, Gold.copy(alpha = 0.7f), CircleShape), contentAlignment = Alignment.Center) {
                Text(result?.title ?: "SPIN", color = if (result == BetColor.WHITE) Night else Color.White,
                    fontSize = if (result == null) 18.sp else 12.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center)
            }
            Spacer(Modifier.height(14.dp))
            Text(message, color = if (message.startsWith("ПОБЕДА")) Gold else Color.LightGray, fontSize = 13.sp, textAlign = TextAlign.Center)
            Spacer(Modifier.height(14.dp))
            Button(onClick = { spin() }, enabled = stake in 1..balance,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Night),
                shape = RoundedCornerShape(14.dp)) {
                Text("КРУТИТЬ РУЛЕТКУ", fontWeight = FontWeight.Black, letterSpacing = 1.sp)
            }
            Spacer(Modifier.height(10.dp))
            TextButton(onClick = {
                balance = 1_000; stake = 50; result = null
                message = "Баланс восстановлен. Удачи!"
            }) { Text("СБРОСИТЬ ДЕМО-БАЛАНС", color = Color.Gray, fontSize = 11.sp) }
            Spacer(Modifier.weight(1f))
            Text("ТОЛЬКО ВИРТУАЛЬНЫЕ ФИШКИ · РЕАЛЬНЫЕ ДЕНЬГИ НЕ ИСПОЛЬЗУЮТСЯ",
                color = Color.Gray, fontSize = 9.sp, textAlign = TextAlign.Center, letterSpacing = 0.5.sp)
        }
    }
}
