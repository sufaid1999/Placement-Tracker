package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DailyRoutineEntity
import com.example.data.model.StudySprintLog
import com.example.ui.StreakInfo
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

@Composable
fun AnalyticsStreaksView(
    routines: List<DailyRoutineEntity>,
    sprints: List<StudySprintLog>,
    streakInfo: StreakInfo,
    modifier: Modifier = Modifier
) {
    val totalDsaSolved = remember(routines) {
        routines.sumOf { it.dsaProblemsSolved }
    }

    val totalStudyHours = remember(sprints) {
        val mins = sprints.sumOf { it.durationMinutes }
        mins / 60f
    }

    val wakeUp430Count = remember(routines) {
        routines.count { it.wakeUp430 }
    }

    val last31Days = remember(routines) {
        routines.sortedBy { it.date }.takeLast(31)
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp)
            .testTag("analytics_streaks_view"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Daily Target Score Section from Design HTML
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp)),
                colors = CardDefaults.cardColors(containerColor = GeoCardBg),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "DAILY TARGET SCORE",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = GeoTextSecondary,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "88%",
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Black,
                            color = GeoBluePrimary
                        )
                    }

                    // Rotating indicator badge from HTML design
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .border(4.dp, GeoBluePrimary, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "+12",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Black,
                            color = GeoBluePrimary
                        )
                    }
                }
            }
        }

        // Streaks Banner Card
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
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = CircleShape,
                                color = GeoPurpleLight
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.LocalFireDepartment,
                                        contentDescription = "Fire Streak",
                                        tint = Color(0xFFF97316),
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${streakInfo.currentStreakDays} DAY STREAK",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Black,
                                        color = GeoPurpleDark
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Best Streak: ${streakInfo.bestStreakDays} Days • 4:30 AM Wake Streak: ${streakInfo.wakeUp430StreakDays} Days",
                            fontSize = 11.sp,
                            color = GeoTextSecondary
                        )
                    }
                }
            }
        }

        // Daily Quotas 2-Grid (from HTML Design: Next Sprint & Daily Quota)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Next Sprint card
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
                    border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "NEXT SPRINT",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = GeoTextSecondary,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Spring Boot Core",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = GeoBluePrimary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { 0.35f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(5.dp)
                                .clip(CircleShape),
                            color = GeoBluePrimary,
                            trackColor = GeoBorderLight
                        )
                    }
                }

                // Daily Quota card
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(16.dp)),
                    colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
                    border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "DAILY QUOTA",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = GeoTextSecondary,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "$totalDsaSolved / 20 DSA",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = GeoBluePrimary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { (totalDsaSolved / 20f).coerceIn(0.1f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(5.dp)
                                .clip(CircleShape),
                            color = GeoBluePrimary,
                            trackColor = GeoBorderLight
                        )
                    }
                }
            }
        }

        // 31-Day Activity Heatmap Grid
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.DateRange,
                                contentDescription = "Heatmap",
                                tint = GeoBluePrimary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "31-Day Activity Heatmap",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = GeoTextPrimary
                            )
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Less", fontSize = 9.sp, color = GeoTextMuted)
                            Box(modifier = Modifier.size(10.dp).background(GeoCardBg, RoundedCornerShape(2.dp)))
                            Box(modifier = Modifier.size(10.dp).background(GeoBlueContainer, RoundedCornerShape(2.dp)))
                            Box(modifier = Modifier.size(10.dp).background(GeoBluePrimary.copy(alpha = 0.6f), RoundedCornerShape(2.dp)))
                            Box(modifier = Modifier.size(10.dp).background(GeoBluePrimary, RoundedCornerShape(2.dp)))
                            Text("More", fontSize = 9.sp, color = GeoTextMuted)
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        val chunks = last31Days.chunked(7)
                        chunks.forEach { weekList ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                weekList.forEach { dayEntity ->
                                    val score = dayEntity.calculateScorePercent()
                                    val cellColor = when {
                                        score >= 80 -> GeoBluePrimary
                                        score >= 60 -> GeoBluePrimary.copy(alpha = 0.7f)
                                        score >= 30 -> GeoBlueContainer
                                        else -> GeoCardBg
                                    }

                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(cellColor)
                                            .border(
                                                0.5.dp,
                                                if (dayEntity.wakeUp430) GeoAmber else GeoBorder,
                                                RoundedCornerShape(6.dp)
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        val dayNum = dayEntity.date.takeLast(2)
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            Text(
                                                text = dayNum,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (score >= 60) Color.White else GeoTextPrimary
                                            )
                                            if (dayEntity.wakeUp430) {
                                                Icon(
                                                    imageVector = Icons.Filled.Star,
                                                    contentDescription = "★",
                                                    tint = if (score >= 60) GeoAmber else GeoAmber,
                                                    modifier = Modifier.size(8.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                                if (weekList.size < 7) {
                                    repeat(7 - weekList.size) {
                                        Spacer(modifier = Modifier.size(34.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Subject Distribution
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "Subject Study Volume Distribution",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = GeoTextPrimary
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    val subjectDistribution = listOf(
                        Triple("DSA & Problem Solving", "35%", GeoBluePrimary),
                        Triple("Java / Spring Boot Backend", "25%", GeoPurplePrimary),
                        Triple("DBMS & SQL Systems", "15%", Color(0xFF0D9488)),
                        Triple("OOP & System Architecture", "10%", Color(0xFF7C3AED)),
                        Triple("Aptitude & English Prep", "15%", GeoAmber)
                    )

                    subjectDistribution.forEach { (name, percent, color) ->
                        Column(modifier = Modifier.padding(vertical = 4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = name, fontSize = 11.sp, color = GeoTextSecondary)
                                Text(text = percent, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = color)
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            LinearProgressIndicator(
                                progress = { percent.replace("%", "").toFloat() / 100f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .clip(CircleShape),
                                color = color,
                                trackColor = GeoBorderLight
                            )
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
