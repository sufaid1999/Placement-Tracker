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
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.NightlightRound
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DailyRoutineEntity
import com.example.data.repository.PlacementRepository
import com.example.ui.theme.GeoAmber
import com.example.ui.theme.GeoBluePrimary
import com.example.ui.theme.GeoBlueSurface
import com.example.ui.theme.GeoBorder
import com.example.ui.theme.GeoBorderLight
import com.example.ui.theme.GeoCardBg
import com.example.ui.theme.GeoCardWhite
import com.example.ui.theme.GeoDarkBar
import com.example.ui.theme.GeoDarkBarBorder
import com.example.ui.theme.GeoDarkCard
import com.example.ui.theme.GeoDarkCardSurface
import com.example.ui.theme.GeoEmerald
import com.example.ui.theme.GeoLilac
import com.example.ui.theme.GeoPurpleDark
import com.example.ui.theme.GeoPurpleLight
import com.example.ui.theme.GeoPurplePrimary
import com.example.ui.theme.GeoTextMuted
import com.example.ui.theme.GeoTextPrimary
import com.example.ui.theme.GeoTextSecondary
import com.example.ui.theme.GeoTextSubtle
import java.util.Calendar

data class GeometricHourItem(
    val hour24: Int,
    val timeLabel: String,
    val activityTitle: String,
    val category: String,
    val details: String,
    val icon: ImageVector,
    val isPriorityStar: Boolean = false,
    val boundFieldKey: String? = null
)

@Composable
fun Timeline24HoursView(
    todayRoutine: DailyRoutineEntity?,
    onToggleField: (String) -> Unit,
    onWaterChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val currentHour = remember { Calendar.getInstance().get(Calendar.HOUR_OF_DAY) }
    val currentMinute = remember { Calendar.getInstance().get(Calendar.MINUTE) }
    val routine = todayRoutine ?: DailyRoutineEntity(date = PlacementRepository.getTodayDate())

    val hourParts = remember {
        listOf(
            GeometricHourItem(0, "00:00 - 01:00", "Night Sleep / Transition", "Sleep", "Wind down, lights out", Icons.Filled.NightlightRound, boundFieldKey = "nightSleep"),
            GeometricHourItem(1, "01:00 - 02:00", "Deep Night Sleep", "Sleep", "REM Sleep & restoration", Icons.Filled.NightlightRound, boundFieldKey = "nightSleep"),
            GeometricHourItem(2, "02:00 - 03:00", "Deep Night Sleep", "Sleep", "Cognitive recharge", Icons.Filled.NightlightRound, boundFieldKey = "nightSleep"),
            GeometricHourItem(3, "03:00 - 04:00", "Deep Night Sleep", "Sleep", "Final cycle before 4:30 AM wake", Icons.Filled.NightlightRound, boundFieldKey = "nightSleep"),
            GeometricHourItem(4, "04:00 - 05:00", "4:30 AM Wake-Up (★★★)", "Core Protocol", "Hydrate, face wash, start DSA sprint", Icons.Filled.Alarm, isPriorityStar = true, boundFieldKey = "wakeUp430"),
            GeometricHourItem(5, "05:00 - 06:00", "Study 1 (DSA Problem Solving)", "Sprint", "04:30-05:30 DSA & 05:30 Spring Boot start", Icons.Filled.Code, boundFieldKey = "study1Dsa"),
            GeometricHourItem(6, "06:00 - 07:00", "Study 2 (Spring Boot / Java)", "Sprint", "Backend architecture & core Java", Icons.Filled.Book, boundFieldKey = "study2SpringBoot"),
            GeometricHourItem(7, "07:00 - 08:00", "Fresh, Ready & College Commute", "Morning", "06:30-07:30 Fresh/Ready & Head to College", Icons.Filled.WbSunny, boundFieldKey = "freshReady"),
            GeometricHourItem(8, "08:00 - 09:00", "College / Deep Study Block 1", "Deep Work", "Core lectures, labs, system coding", Icons.Filled.School, boundFieldKey = "collegeDeepStudy"),
            GeometricHourItem(9, "09:00 - 10:00", "College / Deep Study Block 2", "Deep Work", "Placement practice & discussions", Icons.Filled.School, boundFieldKey = "collegeDeepStudy"),
            GeometricHourItem(10, "10:00 - 11:00", "College / Deep Study Block 3", "Deep Work", "Algorithms & theory implementation", Icons.Filled.School, boundFieldKey = "collegeDeepStudy"),
            GeometricHourItem(11, "11:00 - 12:00", "College / Deep Study Block 4", "Deep Work", "Database labs & project development", Icons.Filled.School, boundFieldKey = "collegeDeepStudy"),
            GeometricHourItem(12, "12:00 - 13:00", "College / Deep Study Block 5", "Deep Work", "OOP & System design notes", Icons.Filled.School, boundFieldKey = "collegeDeepStudy"),
            GeometricHourItem(13, "13:00 - 14:00", "College Final Sprint & Wrap Up", "Deep Work", "Wrap up day tasks & commute back", Icons.Filled.School, boundFieldKey = "collegeDeepStudy"),
            GeometricHourItem(14, "14:00 - 15:00", "Lunch + Free Relaxation", "Nutrition", "Wholesome meal & uncompressed rest", Icons.Filled.Restaurant, boundFieldKey = "lunchFree"),
            GeometricHourItem(15, "15:00 - 16:00", "15:30 Power Sleep Kickoff", "Rest", "Power sleep for second prime shift", Icons.Filled.NightlightRound, boundFieldKey = "powerSleep"),
            GeometricHourItem(16, "16:00 - 17:00", "Power Sleep Active Rest", "Rest", "Deep afternoon recovery", Icons.Filled.NightlightRound, boundFieldKey = "powerSleep"),
            GeometricHourItem(17, "17:00 - 18:00", "Power Sleep Final & Wake", "Rest", "Wake up refreshed for evening session", Icons.Filled.NightlightRound, boundFieldKey = "powerSleep"),
            GeometricHourItem(18, "18:00 - 19:00", "Market + Study (DBMS) + Water", "Evening", "Grocery/walk + SQL & ACID study", Icons.Filled.LocalDrink, boundFieldKey = "marketDbmsWater"),
            GeometricHourItem(19, "19:00 - 20:00", "DBMS Wrap-Up & Hydration", "Evening", "Hydrate + SQL queries dry run", Icons.Filled.Book, boundFieldKey = "marketDbmsWater"),
            GeometricHourItem(20, "20:00 - 21:00", "Dinner & Family Time", "Nutrition", "Relaxed dinner, nutrition recharge", Icons.Filled.Restaurant, boundFieldKey = "dinner"),
            GeometricHourItem(21, "21:00 - 22:00", "Dinner Wind Down & Buffer", "Relaxation", "Light reading or Aptitude flashcards", Icons.Filled.Restaurant, boundFieldKey = "dinner"),
            GeometricHourItem(22, "22:00 - 23:00", "22:30 Fun (Gaming / Hobbies)", "Entertainment", "Gaming, mental cooldown", Icons.Filled.SportsEsports, boundFieldKey = "funGame"),
            GeometricHourItem(23, "23:00 - 00:00", "Fun & Prep for Sleep", "Entertainment", "00:30 shut down, prepare 4:30 AM alarm", Icons.Filled.SportsEsports, boundFieldKey = "funGame")
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp)
            .testTag("timeline_24h_view"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Geometric Dark 24-Hour Cycle Card (Directly from Design HTML)
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = GeoDarkCard)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "24-HOUR TIMELINE",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.2.sp,
                            color = GeoLilac
                        )
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = GeoDarkBarBorder
                        ) {
                            Text(
                                text = "NOW: ${String.format("%02d:%02d", currentHour, currentMinute)}",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // 12-block or 24-block Geometric Tick Bars
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        (0 until 12).forEach { blockIndex ->
                            val hourRangeStart = blockIndex * 2
                            val isPast = currentHour > hourRangeStart + 1
                            val isCurrent = currentHour == hourRangeStart || currentHour == hourRangeStart + 1

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(24.dp)
                                    .clip(RoundedCornerShape(2.dp))
                                    .background(
                                        when {
                                            isCurrent -> GeoLilac
                                            isPast -> GeoDarkBar
                                            else -> GeoDarkBar.copy(alpha = 0.3f)
                                        }
                                    )
                                    .border(
                                        width = if (isCurrent) 1.5.dp else 1.dp,
                                        color = if (isCurrent) Color.White else GeoDarkBarBorder,
                                        shape = RoundedCornerShape(2.dp)
                                    )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Hour Markers
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        listOf("00:00", "04:00", "08:00", "12:00", "16:00", "20:00").forEach { label ->
                            Text(
                                text = label,
                                fontSize = 8.sp,
                                color = GeoTextSubtle
                            )
                        }
                    }
                }
            }
        }

        // Hydration Protocol Widget
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "HYDRATION PROTOCOL",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = GeoTextSecondary,
                            letterSpacing = 1.sp
                        )
                        Text(
                            text = "${routine.waterGlasses} / 8 Glasses (~${(routine.waterGlasses * 0.35f).toString().take(3)}L)",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = GeoBluePrimary
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        (1..8).forEach { index ->
                            val filled = index <= routine.waterGlasses
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(if (filled) GeoBluePrimary else GeoCardBg)
                                    .border(1.dp, if (filled) GeoBluePrimary else GeoBorder, RoundedCornerShape(4.dp))
                                    .clickable { onWaterChange(if (filled && index == routine.waterGlasses) index - 1 else index) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "$index",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (filled) Color.White else GeoTextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }

        // 24 Hour Parts List
        items(hourParts, key = { it.hour24 }) { item ->
            val isNow = item.hour24 == currentHour
            val isChecked = when (item.boundFieldKey) {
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
                        width = if (isNow) 1.5.dp else 1.dp,
                        color = if (isNow) GeoBluePrimary else GeoBorder,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .testTag("hour_part_${item.hour24}"),
                colors = CardDefaults.cardColors(
                    containerColor = if (isNow) GeoBlueSurface else GeoCardWhite
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (item.isPriorityStar) GeoPurpleLight else GeoCardBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.activityTitle,
                                tint = if (item.isPriorityStar) GeoPurplePrimary else GeoBluePrimary,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = item.timeLabel,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isNow) GeoBluePrimary else GeoTextSecondary
                                )
                                if (isNow) {
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Surface(
                                        shape = RoundedCornerShape(3.dp),
                                        color = GeoBluePrimary
                                    ) {
                                        Text(
                                            text = "NOW",
                                            fontSize = 8.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color.White,
                                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                        )
                                    }
                                }
                                if (item.isPriorityStar) {
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Row {
                                        repeat(3) {
                                            Icon(
                                                imageVector = Icons.Filled.Star,
                                                contentDescription = "★",
                                                tint = GeoAmber,
                                                modifier = Modifier.size(9.dp)
                                            )
                                        }
                                    }
                                }
                            }
                            Text(
                                text = item.activityTitle,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = GeoTextPrimary
                            )
                            Text(
                                text = item.details,
                                fontSize = 11.sp,
                                color = GeoTextMuted
                            )
                        }
                    }

                    if (item.boundFieldKey != null) {
                        Box(
                            modifier = Modifier
                                .size(26.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(if (isChecked) GeoBluePrimary else Color.Transparent)
                                .border(1.5.dp, GeoBluePrimary, RoundedCornerShape(4.dp))
                            .clickable { onToggleField(item.boundFieldKey) }
                            .testTag("check_hour_${item.hour24}"),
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
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
