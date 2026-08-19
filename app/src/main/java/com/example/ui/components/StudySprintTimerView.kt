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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.StudySprintLog
import com.example.ui.theme.GeoAmber
import com.example.ui.theme.GeoBlueContainer
import com.example.ui.theme.GeoBluePrimary
import com.example.ui.theme.GeoBlueSurface
import com.example.ui.theme.GeoBorder
import com.example.ui.theme.GeoBorderLight
import com.example.ui.theme.GeoCardBg
import com.example.ui.theme.GeoCardWhite
import com.example.ui.theme.GeoEmerald
import com.example.ui.theme.GeoEmeraldLight
import com.example.ui.theme.GeoPurpleDark
import com.example.ui.theme.GeoPurpleLight
import com.example.ui.theme.GeoPurplePrimary
import com.example.ui.theme.GeoTextMuted
import com.example.ui.theme.GeoTextPrimary
import com.example.ui.theme.GeoTextSecondary

@Composable
fun StudySprintTimerView(
    timerRunning: Boolean,
    timerSecondsLeft: Int,
    timerTotalSeconds: Int,
    activeSubject: String,
    activeTopic: String,
    solvedProblemsCount: Int,
    activeDifficulty: String,
    sprintNotes: String,
    sprintsList: List<StudySprintLog>,
    onStartPreset: (Int) -> Unit,
    onTogglePause: () -> Unit,
    onResetTimer: (Int) -> Unit,
    onSubjectChange: (String) -> Unit,
    onTopicChange: (String) -> Unit,
    onProblemDelta: (Int) -> Unit,
    onDifficultyChange: (String) -> Unit,
    onNotesChange: (String) -> Unit,
    onFinishSprint: () -> Unit,
    onDeleteSprint: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val minutesLeft = timerSecondsLeft / 60
    val secondsRemainder = timerSecondsLeft % 60
    val timeFormatted = String.format("%02d:%02d", minutesLeft, secondsRemainder)
    val progress = if (timerTotalSeconds > 0) {
        (timerTotalSeconds - timerSecondsLeft).toFloat() / timerTotalSeconds.toFloat()
    } else 0f

    val subjects = listOf(
        "DSA",
        "Java / Spring Boot",
        "DBMS",
        "OOP",
        "Aptitude",
        "English Communication",
        "Coding"
    )

    val subjectScrollState = rememberScrollState()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp)
            .testTag("study_sprint_timer_view"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Geometric Timer Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp)),
                colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "PLACEMENT SPRINT ENGINE",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = GeoPurplePrimary,
                            letterSpacing = 1.sp
                        )

                        Surface(
                            shape = CircleShape,
                            color = if (timerRunning) GeoEmeraldLight else GeoCardBg
                        ) {
                            Text(
                                text = if (timerRunning) "● RUNNING" else "PAUSED",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (timerRunning) GeoEmerald else GeoTextSecondary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Circular Progress Dial
                    Box(
                        modifier = Modifier.size(180.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            progress = { 1f },
                            modifier = Modifier.size(170.dp),
                            color = GeoCardBg,
                            strokeWidth = 8.dp
                        )
                        CircularProgressIndicator(
                            progress = { progress },
                            modifier = Modifier.size(170.dp),
                            color = GeoBluePrimary,
                            strokeWidth = 8.dp
                        )

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = timeFormatted,
                                fontSize = 36.sp,
                                fontWeight = FontWeight.Black,
                                color = GeoTextPrimary,
                                fontFamily = FontFamily.Monospace
                            )
                            Text(
                                text = activeSubject,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = GeoBluePrimary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Duration presets
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        listOf(15, 25, 50, 90).forEach { mins ->
                            val isSelected = timerTotalSeconds == mins * 60
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (isSelected) GeoBluePrimary else GeoCardBg)
                                    .border(1.dp, if (isSelected) GeoBluePrimary else GeoBorder, RoundedCornerShape(6.dp))
                                    .clickable { onStartPreset(mins) }
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                                    .testTag("preset_${mins}m"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${mins}m",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isSelected) Color.White else GeoTextSecondary
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Timer Control Actions
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { onResetTimer(timerTotalSeconds / 60) },
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(GeoCardBg)
                                .border(1.dp, GeoBorder, CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Refresh,
                                contentDescription = "Reset Timer",
                                tint = GeoTextSecondary
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Box(
                            modifier = Modifier
                                .height(46.dp)
                                .width(120.dp)
                                .clip(RoundedCornerShape(23.dp))
                                .background(if (timerRunning) GeoAmber else GeoBluePrimary)
                                .clickable { onTogglePause() }
                                .testTag("timer_toggle_btn"),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (timerRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                    contentDescription = "Toggle Timer",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (timerRunning) "PAUSE" else "START",
                                    fontWeight = FontWeight.Black,
                                    fontSize = 13.sp,
                                    color = Color.White
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(GeoPurpleLight)
                                .border(1.dp, GeoPurplePrimary, CircleShape)
                                .clickable { onFinishSprint() }
                                .testTag("finish_sprint_btn"),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Done,
                                contentDescription = "Finish Sprint",
                                tint = GeoPurplePrimary
                            )
                        }
                    }
                }
            }
        }

        // Sprint Configuration Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
                border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Sprint Configuration & Problem Tracker",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = GeoTextPrimary
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "SELECT DOMAIN / SUBJECT",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = GeoTextSecondary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(subjectScrollState),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        subjects.forEach { subj ->
                            val isSelected = subj == activeSubject
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (isSelected) GeoPurplePrimary else GeoCardBg)
                                    .border(1.dp, if (isSelected) GeoPurplePrimary else GeoBorder, RoundedCornerShape(6.dp))
                                    .clickable { onSubjectChange(subj) }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                                    .testTag("subj_$subj"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = subj,
                                    fontSize = 11.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) Color.White else GeoTextSecondary
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Solved Problems Counter
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(GeoCardBg)
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Solved Problems in Sprint",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = GeoTextPrimary
                            )
                            Text(
                                text = "Live counter for DSA / Coding questions",
                                fontSize = 10.sp,
                                color = GeoTextMuted
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            IconButton(
                                onClick = { onProblemDelta(-1) },
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(GeoCardWhite)
                                    .border(1.dp, GeoBorder, CircleShape)
                            ) {
                                Icon(Icons.Filled.Remove, contentDescription = "-1", tint = GeoTextSecondary, modifier = Modifier.size(16.dp))
                            }

                            Text(
                                text = "$solvedProblemsCount",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Black,
                                color = GeoBluePrimary,
                                modifier = Modifier.padding(horizontal = 4.dp)
                            )

                            IconButton(
                                onClick = { onProblemDelta(1) },
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(GeoBluePrimary)
                            ) {
                                Icon(Icons.Filled.Add, contentDescription = "+1", tint = Color.White, modifier = Modifier.size(16.dp))
                            }

                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(GeoPurplePrimary)
                                    .clickable { onProblemDelta(5) }
                                    .padding(horizontal = 8.dp, vertical = 6.dp)
                            ) {
                                Text("+5", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = activeTopic,
                        onValueChange = onTopicChange,
                        label = { Text("Topic / Chapter (e.g. Dynamic Programming, Spring JPA)") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("topic_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GeoBluePrimary,
                            unfocusedBorderColor = GeoBorder,
                            focusedTextColor = GeoTextPrimary,
                            unfocusedTextColor = GeoTextSecondary
                        ),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = sprintNotes,
                        onValueChange = onNotesChange,
                        label = { Text("Quick Sprint Notes & Key Learnings") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("notes_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GeoPurplePrimary,
                            unfocusedBorderColor = GeoBorder,
                            focusedTextColor = GeoTextPrimary,
                            unfocusedTextColor = GeoTextSecondary
                        ),
                        maxLines = 2
                    )
                }
            }
        }

        // Today's Logged Sprints List
        item {
            Text(
                text = "TODAY'S LOGGED SPRINTS",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = GeoTextSecondary,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }

        if (sprintsList.isEmpty()) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = GeoCardWhite),
                    border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(GeoBorder))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No study sprints logged today yet. Start a timer to log your focus hours!",
                            color = GeoTextMuted,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        } else {
            items(sprintsList, key = { it.id }) { sprint ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, GeoBorder, RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = GeoCardWhite)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = sprint.subject,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = GeoTextPrimary
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = GeoBlueSurface
                                ) {
                                    Text(
                                        text = "${sprint.durationMinutes} mins",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = GeoBluePrimary,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                if (sprint.dsaProblemsSolved > 0) {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Surface(
                                        shape = RoundedCornerShape(4.dp),
                                        color = GeoEmeraldLight
                                    ) {
                                        Text(
                                            text = "+${sprint.dsaProblemsSolved} Problems",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = GeoEmerald,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                            if (sprint.topic.isNotBlank()) {
                                Text(
                                    text = "Topic: ${sprint.topic}",
                                    fontSize = 11.sp,
                                    color = GeoTextSecondary
                                )
                            }
                            if (sprint.notes.isNotBlank()) {
                                Text(
                                    text = "Notes: ${sprint.notes}",
                                    fontSize = 11.sp,
                                    color = GeoTextMuted
                                )
                            }
                        }

                        IconButton(
                            onClick = { onDeleteSprint(sprint.id) },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Delete,
                                contentDescription = "Delete Log",
                                tint = GeoTextMuted,
                                modifier = Modifier.size(16.dp)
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
