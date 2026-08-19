package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DailyRoutineEntity
import com.example.data.repository.PlacementRepository
import com.example.ui.MatrixRange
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
import com.example.ui.theme.GeoRose
import com.example.ui.theme.GeoTextMuted
import com.example.ui.theme.GeoTextPrimary
import com.example.ui.theme.GeoTextSecondary

data class MatrixColumnHeader(
    val key: String,
    val title: String,
    val subtitle: String,
    val widthDp: Int,
    val isPriorityStar: Boolean = false
)

@Composable
fun CalendarMatrixView(
    routines: List<DailyRoutineEntity>,
    todayDate: String,
    selectedRange: MatrixRange,
    onRangeSelected: (MatrixRange) -> Unit,
    onToggleCell: (date: String, key: String) -> Unit,
    modifier: Modifier = Modifier
) {
    val columns = remember {
        listOf(
            MatrixColumnHeader("wakeUp430", "4:30 AM Wake", "★★★ Priority", 115, isPriorityStar = true),
            MatrixColumnHeader("study1Dsa", "04:30-05:30", "Study 1 (DSA)", 110),
            MatrixColumnHeader("study2SpringBoot", "05:30-06:30", "Study 2 (Java)", 115),
            MatrixColumnHeader("freshReady", "06:30-07:30", "Fresh / Ready", 100),
            MatrixColumnHeader("collegeDeepStudy", "07:30-14:00", "College / Deep", 115),
            MatrixColumnHeader("lunchFree", "14:00-15:30", "Lunch + Free", 100),
            MatrixColumnHeader("powerSleep", "15:30-18:00", "Power Sleep", 105),
            MatrixColumnHeader("marketDbmsWater", "18:00-19:30", "Market + DBMS", 115),
            MatrixColumnHeader("dinner", "20:00-22:30", "Dinner & Relax", 100),
            MatrixColumnHeader("funGame", "22:30-00:30", "Fun (Game)", 100),
            MatrixColumnHeader("nightSleep", "00:30-04:30", "Night Sleep", 105),
            MatrixColumnHeader("subjects", "Subjects", "Studied Today", 130),
            MatrixColumnHeader("score", "Score", "Daily %", 100)
        )
    }

    val filteredRoutines = remember(routines, selectedRange) {
        routines.sortedByDescending { it.date }.take(selectedRange.days)
    }

    val horizontalScrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp)
            .testTag("calendar_matrix_view")
    ) {
        // Top Range Selection & Active Row Indicator
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "CALENDAR MATRIX (${selectedRange.label.uppercase()})",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = GeoTextSecondary,
                    letterSpacing = 0.5.sp
                )
                Text(
                    text = "High-precision daily routine protocol",
                    fontSize = 11.sp,
                    color = GeoTextMuted
                )
            }

            // 7D / 14D / 30D Filter Buttons
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                MatrixRange.values().forEach { range ->
                    val isSelected = range == selectedRange
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (isSelected) GeoBluePrimary else GeoCardBg)
                            .border(1.dp, if (isSelected) GeoBluePrimary else GeoBorder, RoundedCornerShape(6.dp))
                            .clickable { onRangeSelected(range) }
                            .padding(horizontal = 8.dp, vertical = 5.dp)
                            .testTag("range_${range.days}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = range.label,
                            fontSize = 10.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color.White else GeoTextSecondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Geometric Balanced Card Matrix Table
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
            border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Table Header Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(GeoBorderLight)
                        .padding(vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .width(95.dp)
                            .padding(start = 12.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = "DATE",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = GeoTextSecondary,
                            letterSpacing = 1.sp
                        )
                    }

                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .horizontalScroll(horizontalScrollState)
                    ) {
                        columns.forEach { col ->
                            Box(
                                modifier = Modifier
                                    .width(col.widthDp.dp)
                                    .padding(horizontal = 4.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    if (col.isPriorityStar) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = col.title,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = GeoBluePrimary
                                            )
                                            Spacer(modifier = Modifier.width(2.dp))
                                            Icon(
                                                imageVector = Icons.Filled.Star,
                                                contentDescription = "★",
                                                tint = GeoAmber,
                                                modifier = Modifier.size(10.dp)
                                            )
                                        }
                                    } else {
                                        Text(
                                            text = col.title,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = GeoTextSecondary
                                        )
                                    }
                                    Text(
                                        text = col.subtitle,
                                        fontSize = 9.sp,
                                        color = GeoTextMuted,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }

                // Table Rows
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    items(filteredRoutines, key = { it.date }) { routine ->
                        val isToday = routine.date == todayDate
                        val score = routine.calculateScorePercent()

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(if (isToday) GeoBlueSurface else GeoCardWhite)
                                .border(
                                    width = 0.5.dp,
                                    color = if (isToday) GeoBluePrimary.copy(alpha = 0.3f) else GeoBorderLight
                                )
                                .padding(vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Date Column (Row Header)
                            Column(
                                modifier = Modifier
                                    .width(95.dp)
                                    .padding(start = 12.dp)
                            ) {
                                Text(
                                    text = if (isToday) "TODAY" else routine.date.takeLast(5).replace("-", "/"),
                                    fontSize = 11.sp,
                                    fontWeight = if (isToday) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isToday) GeoBluePrimary else GeoTextPrimary
                                )
                                if (isToday) {
                                    Text(
                                        text = PlacementRepository.formatDateDisplay(routine.date).take(3).uppercase(),
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = GeoBluePrimary.copy(alpha = 0.7f)
                                    )
                                }
                            }

                            // Interactive Column Cells
                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .horizontalScroll(horizontalScrollState),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // 1. 4:30 AM Wake Up (★★★)
                                GeometricMatrixCheckCell(
                                    checked = routine.wakeUp430,
                                    widthDp = 115,
                                    isPriorityStar = true,
                                    isToday = isToday,
                                    onClick = { onToggleCell(routine.date, "wakeUp430") }
                                )

                                // 2. Study 1 (DSA)
                                GeometricMatrixCheckCell(
                                    checked = routine.study1Dsa,
                                    widthDp = 110,
                                    isToday = isToday,
                                    onClick = { onToggleCell(routine.date, "study1Dsa") }
                                )

                                // 3. Study 2 (Spring Boot/Java)
                                GeometricMatrixCheckCell(
                                    checked = routine.study2SpringBoot,
                                    widthDp = 115,
                                    isToday = isToday,
                                    onClick = { onToggleCell(routine.date, "study2SpringBoot") }
                                )

                                // 4. Fresh / Ready
                                GeometricMatrixCheckCell(
                                    checked = routine.freshReady,
                                    widthDp = 100,
                                    isToday = isToday,
                                    onClick = { onToggleCell(routine.date, "freshReady") }
                                )

                                // 5. College / Deep Study
                                GeometricMatrixCheckCell(
                                    checked = routine.collegeDeepStudy,
                                    widthDp = 115,
                                    isToday = isToday,
                                    onClick = { onToggleCell(routine.date, "collegeDeepStudy") }
                                )

                                // 6. Lunch + Free
                                GeometricMatrixCheckCell(
                                    checked = routine.lunchFree,
                                    widthDp = 100,
                                    isToday = isToday,
                                    onClick = { onToggleCell(routine.date, "lunchFree") }
                                )

                                // 7. Power Sleep
                                GeometricMatrixCheckCell(
                                    checked = routine.powerSleep,
                                    widthDp = 105,
                                    isToday = isToday,
                                    onClick = { onToggleCell(routine.date, "powerSleep") }
                                )

                                // 8. Market + DBMS
                                GeometricMatrixCheckCell(
                                    checked = routine.marketDbmsWater,
                                    widthDp = 115,
                                    isToday = isToday,
                                    onClick = { onToggleCell(routine.date, "marketDbmsWater") }
                                )

                                // 9. Dinner
                                GeometricMatrixCheckCell(
                                    checked = routine.dinner,
                                    widthDp = 100,
                                    isToday = isToday,
                                    onClick = { onToggleCell(routine.date, "dinner") }
                                )

                                // 10. Fun (Game)
                                GeometricMatrixCheckCell(
                                    checked = routine.funGame,
                                    widthDp = 100,
                                    isToday = isToday,
                                    onClick = { onToggleCell(routine.date, "funGame") }
                                )

                                // 11. Night Sleep
                                GeometricMatrixCheckCell(
                                    checked = routine.nightSleep,
                                    widthDp = 105,
                                    isToday = isToday,
                                    onClick = { onToggleCell(routine.date, "nightSleep") }
                                )

                                // 12. Subjects Studied
                                Box(
                                    modifier = Modifier
                                        .width(130.dp)
                                        .padding(horizontal = 4.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = if (routine.subjectsStudied.isNotBlank()) routine.subjectsStudied else "—",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = if (routine.subjectsStudied.isNotBlank()) GeoBluePrimary else GeoTextMuted,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        textAlign = TextAlign.Center
                                    )
                                }

                                // 13. Daily Score %
                                Box(
                                    modifier = Modifier
                                        .width(100.dp)
                                        .padding(horizontal = 4.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "$score%",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (score >= 70) GeoBluePrimary else GeoTextSecondary
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        LinearProgressIndicator(
                                            progress = { score / 100f },
                                            modifier = Modifier
                                                .fillMaxWidth(0.7f)
                                                .height(3.dp)
                                                .clip(CircleShape),
                                            color = if (score >= 70) GeoBluePrimary else GeoPurplePrimary,
                                            trackColor = GeoBorderLight
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GeometricMatrixCheckCell(
    checked: Boolean,
    widthDp: Int,
    isPriorityStar: Boolean = false,
    isToday: Boolean = false,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .width(widthDp.dp)
            .padding(horizontal = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        if (isToday) {
            // Interactive square box from Design HTML
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(if (checked) GeoBluePrimary else Color.Transparent)
                    .border(1.5.dp, GeoBluePrimary, RoundedCornerShape(3.dp))
                    .clickable { onClick() },
                contentAlignment = Alignment.Center
            ) {
                if (checked) {
                    if (isPriorityStar) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = "Star Check",
                            tint = Color.White,
                            modifier = Modifier.size(12.dp)
                        )
                    } else {
                        Text(
                            text = "✓",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black
                        )
                    }
                }
            }
        } else {
            // History row tick / cross
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clickable { onClick() },
                contentAlignment = Alignment.Center
            ) {
                if (checked) {
                    Text(
                        text = "✓",
                        color = GeoEmerald,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black
                    )
                } else {
                    Text(
                        text = "✕",
                        color = GeoRose.copy(alpha = 0.5f),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
