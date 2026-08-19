package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.NightlightRound
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DailyRoutineEntity
import com.example.data.repository.PlacementRepository
import com.example.ui.theme.GeoAmber
import com.example.ui.theme.GeoBlueContainer
import com.example.ui.theme.GeoBluePrimary
import com.example.ui.theme.GeoBlueSurface
import com.example.ui.theme.GeoBorder
import com.example.ui.theme.GeoBorderLight
import com.example.ui.theme.GeoCardBg
import com.example.ui.theme.GeoCardWhite
import com.example.ui.theme.GeoEmerald
import com.example.ui.theme.GeoPurpleDark
import com.example.ui.theme.GeoPurpleLight
import com.example.ui.theme.GeoPurplePrimary
import com.example.ui.theme.GeoTextMuted
import com.example.ui.theme.GeoTextPrimary
import com.example.ui.theme.GeoTextSecondary
import androidx.compose.ui.graphics.vector.ImageVector

data class RoutineChecklistItem(
    val key: String,
    val time: String,
    val title: String,
    val description: String,
    val icon: ImageVector,
    val accentColor: Color,
    val isPriorityStar: Boolean = false
)

@Composable
fun DailyProtocolChecklistView(
    todayRoutine: DailyRoutineEntity?,
    onToggleCell: (String, String) -> Unit,
    onWaterChange: (String, Int) -> Unit,
    onDsaDelta: (String, Int) -> Unit,
    onNotesSave: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    val routine = todayRoutine ?: DailyRoutineEntity(date = PlacementRepository.getTodayDate())
    val score = routine.calculateScorePercent()

    var notesText by remember(routine.notes) { mutableStateOf(routine.notes) }

    val checklistItems = remember {
        listOf(
            RoutineChecklistItem("wakeUp430", "04:30 AM", "4:30 AM Wake-Up (★★★)", "Dedicated wake-up habit. Star of the day.", Icons.Filled.Alarm, GeoPurplePrimary, isPriorityStar = true),
            RoutineChecklistItem("study1Dsa", "04:30 - 05:30", "Study 1 (DSA Problem Solving)", "High-focus DSA algorithms & pattern solving", Icons.Filled.Code, GeoBluePrimary),
            RoutineChecklistItem("study2SpringBoot", "05:30 - 06:30", "Study 2 (Spring Boot / Java)", "Core Java, Microservices & Spring annotations", Icons.Filled.Book, GeoPurplePrimary),
            RoutineChecklistItem("freshReady", "06:30 - 07:30", "Fresh / Ready & Breakfast", "Shower, morning fuel & college prep", Icons.Filled.WbSunny, Color(0xFF0D9488)),
            RoutineChecklistItem("collegeDeepStudy", "07:30 - 14:00", "College / Deep Study Block", "Deep work, lab coding & lectures", Icons.Filled.School, Color(0xFF7C3AED)),
            RoutineChecklistItem("lunchFree", "14:00 - 15:30", "Lunch + Free Relaxation", "Wholesome lunch and buffer downtime", Icons.Filled.Restaurant, GeoEmerald),
            RoutineChecklistItem("powerSleep", "15:30 - 18:00", "Power Sleep (Afternoon Rest)", "Recharge cycle for optimal evening focus", Icons.Filled.NightlightRound, GeoPurplePrimary),
            RoutineChecklistItem("marketDbmsWater", "18:00 - 19:30", "Market + Study (DBMS) + Water", "Evening hydration, SQL & DBMS revision", Icons.Filled.LocalDrink, GeoBluePrimary),
            RoutineChecklistItem("dinner", "20:00 - 22:30", "Dinner & Evening Break", "Healthy meal & light family buffer", Icons.Filled.Restaurant, GeoEmerald),
            RoutineChecklistItem("funGame", "22:30 - 00:30", "Fun (Gaming / Hobbies)", "Uncompressed entertainment & destress", Icons.Filled.SportsEsports, GeoAmber),
            RoutineChecklistItem("nightSleep", "00:30 - 04:30", "Night Sleep (Deep Sleep)", "Lights out for restorative 4-hour night cycle", Icons.Filled.NightlightRound, GeoPurplePrimary)
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp)
            .testTag("daily_protocol_view"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Daily Score Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp)),
                colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Daily Target Score",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = GeoTextPrimary
                            )
                            Text(
                                text = "4:30 AM (★★★) + 10 Schedule Checkpoints",
                                fontSize = 11.sp,
                                color = GeoTextSecondary
                            )
                        }

                        Text(
                            text = "$score%",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Black,
                            color = GeoBluePrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    LinearProgressIndicator(
                        progress = { score / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(CircleShape),
                        color = GeoBluePrimary,
                        trackColor = GeoBorderLight
                    )
                }
            }
        }

        // Hydration & DSA Daily Widgets
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Water Tracker
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp)),
                    colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
                    border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.LocalDrink, contentDescription = "Water", tint = GeoBluePrimary, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Water Intake", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = GeoTextPrimary)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("${routine.waterGlasses} / 8 Glasses", fontSize = 14.sp, fontWeight = FontWeight.Black, color = GeoBluePrimary)
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            IconButton(
                                onClick = { onWaterChange(routine.date, (routine.waterGlasses - 1).coerceAtLeast(0)) },
                                modifier = Modifier.size(28.dp).clip(CircleShape).background(GeoCardBg)
                            ) {
                                Icon(Icons.Filled.Remove, contentDescription = "-1", tint = GeoTextSecondary, modifier = Modifier.size(14.dp))
                            }
                            IconButton(
                                onClick = { onWaterChange(routine.date, (routine.waterGlasses + 1).coerceAtMost(12)) },
                                modifier = Modifier.size(28.dp).clip(CircleShape).background(GeoBluePrimary)
                            ) {
                                Icon(Icons.Filled.Add, contentDescription = "+1", tint = Color.White, modifier = Modifier.size(14.dp))
                            }
                        }
                    }
                }

                // DSA Solved Today
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(14.dp)),
                    colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
                    border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Code, contentDescription = "DSA", tint = GeoPurplePrimary, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("DSA Solved", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = GeoTextPrimary)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("${routine.dsaProblemsSolved} Problems", fontSize = 14.sp, fontWeight = FontWeight.Black, color = GeoPurplePrimary)
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            IconButton(
                                onClick = { onDsaDelta(routine.date, -1) },
                                modifier = Modifier.size(28.dp).clip(CircleShape).background(GeoCardBg)
                            ) {
                                Icon(Icons.Filled.Remove, contentDescription = "-1", tint = GeoTextSecondary, modifier = Modifier.size(14.dp))
                            }
                            IconButton(
                                onClick = { onDsaDelta(routine.date, 1) },
                                modifier = Modifier.size(28.dp).clip(CircleShape).background(GeoPurplePrimary)
                            ) {
                                Icon(Icons.Filled.Add, contentDescription = "+1", tint = Color.White, modifier = Modifier.size(14.dp))
                            }
                        }
                    }
                }
            }
        }

        // Daily Protocol Checklist Items
        items(checklistItems, key = { it.key }) { item ->
            val isChecked = when (item.key) {
                "wakeUp430" -> routine.wakeUp430
                "study1Dsa" -> routine.study1Dsa
                "study2SpringBoot" -> routine.study2SpringBoot
                "freshReady" -> routine.freshReady
                "collegeDeepStudy" -> routine.collegeDeepStudy
                "lunchFree" -> routine.lunchFree
                "powerSleep" -> routine.powerSleep
                "marketDbmsWater" -> routine.marketDbmsWater
                "dinner" -> routine.dinner
                "funGame" -> routine.funGame
                "nightSleep" -> routine.nightSleep
                else -> false
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .border(
                        1.dp,
                        if (isChecked) GeoBluePrimary else GeoBorder,
                        RoundedCornerShape(12.dp)
                    )
                    .clickable { onToggleCell(routine.date, item.key) }
                    .testTag("protocol_item_${item.key}"),
                colors = CardDefaults.cardColors(
                    containerColor = if (isChecked) GeoBlueSurface else GeoCardWhite
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (isChecked) GeoBluePrimary.copy(alpha = 0.12f) else GeoCardBg
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title,
                                tint = if (isChecked) GeoBluePrimary else GeoTextSecondary,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = item.time,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (item.isPriorityStar) GeoPurplePrimary else GeoBluePrimary
                                )
                                if (item.isPriorityStar) {
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Row {
                                        repeat(3) {
                                            Icon(
                                                imageVector = Icons.Filled.Star,
                                                contentDescription = "★",
                                                tint = GeoAmber,
                                                modifier = Modifier.size(10.dp)
                                            )
                                        }
                                    }
                                }
                            }
                            Text(
                                text = item.title,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = GeoTextPrimary
                            )
                            Text(
                                text = item.description,
                                fontSize = 11.sp,
                                color = GeoTextMuted
                            )
                        }
                    }

                    // Checkbox Box
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(if (isChecked) GeoBluePrimary else Color.Transparent)
                            .border(1.5.dp, GeoBluePrimary, RoundedCornerShape(4.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isChecked) {
                            Text(
                                text = "✓",
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }
                }
            }
        }

        // Daily Placement Journal card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp)),
                colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Daily Placement Journal & Reflection",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = GeoTextPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = notesText,
                        onValueChange = {
                            notesText = it
                            onNotesSave(routine.date, it)
                        },
                        placeholder = { Text("Log daily interview questions, DSA tricky corner cases, bugs solved...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("daily_notes_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GeoBluePrimary,
                            unfocusedBorderColor = GeoBorder,
                            focusedTextColor = GeoTextPrimary,
                            unfocusedTextColor = GeoTextSecondary
                        ),
                        maxLines = 3
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
