package com.example.ui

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.repository.PlacementRepository
import com.example.ui.components.AnalyticsStreaksView
import com.example.ui.components.CalendarMatrixView
import com.example.ui.components.DailyProtocolChecklistView
import com.example.ui.components.PlacementSubjectsView
import com.example.ui.components.StarWakeUpBanner
import com.example.ui.components.StudySprintTimerView
import com.example.ui.components.Timeline24HoursView
import com.example.ui.theme.GeoAmber
import com.example.ui.theme.GeoBluePrimary
import com.example.ui.theme.GeoBorder
import com.example.ui.theme.GeoCanvas
import com.example.ui.theme.GeoCardBg
import com.example.ui.theme.GeoNavBg
import com.example.ui.theme.GeoNavIndicator
import com.example.ui.theme.GeoPurpleDark
import com.example.ui.theme.GeoPurpleLight
import com.example.ui.theme.GeoPurplePrimary
import com.example.ui.theme.GeoTextMuted
import com.example.ui.theme.GeoTextPrimary
import com.example.ui.theme.GeoTextSecondary

data class NavTabItem(
    val tab: ActiveTab,
    val label: String,
    val icon: ImageVector
)

@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val matrixRange by viewModel.matrixRange.collectAsStateWithLifecycle()
    val allRoutines by viewModel.allRoutines.collectAsStateWithLifecycle()
    val allSprints by viewModel.allSprints.collectAsStateWithLifecycle()
    val streakInfo by viewModel.streakInfo.collectAsStateWithLifecycle()

    val timerRunning by viewModel.timerRunning.collectAsStateWithLifecycle()
    val timerSecondsLeft by viewModel.timerSecondsLeft.collectAsStateWithLifecycle()
    val timerTotalSeconds by viewModel.timerTotalSeconds.collectAsStateWithLifecycle()
    val activeSubject by viewModel.activeSubject.collectAsStateWithLifecycle()
    val activeTopic by viewModel.activeTopic.collectAsStateWithLifecycle()
    val solvedProblemsInSprint by viewModel.solvedProblemsInSprint.collectAsStateWithLifecycle()
    val activeDifficulty by viewModel.activeDifficulty.collectAsStateWithLifecycle()
    val sprintNotes by viewModel.sprintNotes.collectAsStateWithLifecycle()

    val todayRoutine = remember(allRoutines) {
        allRoutines.find { it.date == viewModel.todayDate }
    }

    val todaySprints = remember(allSprints) {
        allSprints.filter { it.date == viewModel.todayDate }
    }

    var timelineSubView by remember { mutableIntStateOf(0) }

    val navItems = remember {
        listOf(
            NavTabItem(ActiveTab.CALENDAR_MATRIX, "Matrix", Icons.Filled.DateRange),
            NavTabItem(ActiveTab.TIMELINE_24H, "24H Cycle", Icons.Filled.Schedule),
            NavTabItem(ActiveTab.STUDY_SPRINT, "Sprint Timer", Icons.Filled.Timer),
            NavTabItem(ActiveTab.SUBJECTS, "Subjects", Icons.Filled.MenuBook),
            NavTabItem(ActiveTab.ANALYTICS, "Analytics", Icons.Filled.Assessment)
        )
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .background(GeoCanvas)
            .testTag("home_screen"),
        topBar = {
            // Clean Geometric Balance Top Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(GeoCanvas)
                    .padding(top = 10.dp, bottom = 6.dp, start = 16.dp, end = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column {
                        Text(
                            text = "PROTOCOL 0430",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = GeoPurplePrimary,
                            letterSpacing = 1.5.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Placement Sprint",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = GeoTextPrimary,
                            letterSpacing = (-0.5).sp
                        )
                    }

                    // Top Right Streak Pill
                    Surface(
                        shape = CircleShape,
                        color = GeoPurpleLight
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.LocalFireDepartment,
                                contentDescription = "Fire Streak",
                                tint = Color(0xFFF97316),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${streakInfo.currentStreakDays} DAY STREAK",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = GeoPurpleDark
                            )
                        }
                    }
                }
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = GeoNavBg,
                contentColor = GeoTextSecondary,
                tonalElevation = 4.dp,
                modifier = Modifier
                    .border(0.5.dp, GeoBorder)
                    .testTag("bottom_nav_bar")
            ) {
                navItems.forEach { item ->
                    val isSelected = selectedTab == item.tab
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { viewModel.selectTab(item.tab) },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.label,
                                tint = if (isSelected) GeoPurplePrimary else GeoTextSecondary
                            )
                        },
                        label = {
                            Text(
                                text = item.label,
                                fontSize = 10.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSelected) GeoPurplePrimary else GeoTextSecondary
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = GeoPurplePrimary,
                            unselectedIconColor = GeoTextSecondary,
                            selectedTextColor = GeoPurplePrimary,
                            unselectedTextColor = GeoTextSecondary,
                            indicatorColor = GeoNavIndicator
                        ),
                        modifier = Modifier.testTag("nav_tab_${item.tab.name.lowercase()}")
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(GeoCanvas)
        ) {
            // Global Star Wake-Up 4:30 AM Banner
            StarWakeUpBanner(
                isAwake430 = todayRoutine?.wakeUp430 == true,
                wakeUpStreak = streakInfo.wakeUp430StreakDays,
                onToggle = { viewModel.toggleMatrixCell(viewModel.todayDate, "wakeUp430") },
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
            )

            // Dynamic Content based on selected tab
            when (selectedTab) {
                ActiveTab.CALENDAR_MATRIX -> {
                    CalendarMatrixView(
                        routines = allRoutines,
                        todayDate = viewModel.todayDate,
                        selectedRange = matrixRange,
                        onRangeSelected = { viewModel.setMatrixRange(it) },
                        onToggleCell = { date, key -> viewModel.toggleMatrixCell(date, key) }
                    )
                }

                ActiveTab.TIMELINE_24H -> {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (timelineSubView == 0) GeoBluePrimary else GeoCardBg)
                                .border(1.dp, if (timelineSubView == 0) GeoBluePrimary else GeoBorder, RoundedCornerShape(8.dp))
                                .clickable { timelineSubView = 0 }
                                .padding(vertical = 7.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "24-Hour Cycle",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (timelineSubView == 0) Color.White else GeoTextSecondary
                            )
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (timelineSubView == 1) GeoBluePrimary else GeoCardBg)
                                .border(1.dp, if (timelineSubView == 1) GeoBluePrimary else GeoBorder, RoundedCornerShape(8.dp))
                                .clickable { timelineSubView = 1 }
                                .padding(vertical = 7.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Daily Protocol Checklist",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (timelineSubView == 1) Color.White else GeoTextSecondary
                            )
                        }
                    }

                    if (timelineSubView == 0) {
                        Timeline24HoursView(
                            todayRoutine = todayRoutine,
                            onToggleField = { key -> viewModel.toggleMatrixCell(viewModel.todayDate, key) },
                            onWaterChange = { count -> viewModel.updateWaterGlasses(viewModel.todayDate, count) }
                        )
                    } else {
                        DailyProtocolChecklistView(
                            todayRoutine = todayRoutine,
                            onToggleCell = { date, key -> viewModel.toggleMatrixCell(date, key) },
                            onWaterChange = { date, count -> viewModel.updateWaterGlasses(date, count) },
                            onDsaDelta = { date, delta -> viewModel.addDsaProblem(date, delta) },
                            onNotesSave = { date, notes -> viewModel.updateNotes(date, notes) }
                        )
                    }
                }

                ActiveTab.STUDY_SPRINT -> {
                    StudySprintTimerView(
                        timerRunning = timerRunning,
                        timerSecondsLeft = timerSecondsLeft,
                        timerTotalSeconds = timerTotalSeconds,
                        activeSubject = activeSubject,
                        activeTopic = activeTopic,
                        solvedProblemsCount = solvedProblemsInSprint,
                        activeDifficulty = activeDifficulty,
                        sprintNotes = sprintNotes,
                        sprintsList = todaySprints,
                        onStartPreset = { mins -> viewModel.startTimer(mins) },
                        onTogglePause = { viewModel.togglePauseTimer() },
                        onResetTimer = { mins -> viewModel.resetTimer(mins) },
                        onSubjectChange = { subj -> viewModel.setTimerSubject(subj) },
                        onTopicChange = { topic -> viewModel.setTimerTopic(topic) },
                        onProblemDelta = { delta -> viewModel.incrementSprintProblemCount(delta) },
                        onDifficultyChange = { diff -> viewModel.setSprintDifficulty(diff) },
                        onNotesChange = { notes -> viewModel.setSprintNotes(notes) },
                        onFinishSprint = { viewModel.finishCurrentSprint() },
                        onDeleteSprint = { id -> viewModel.deleteSprintLog(id) }
                    )
                }

                ActiveTab.SUBJECTS -> {
                    PlacementSubjectsView(
                        subjects = viewModel.allSubjects,
                        onStartSprintForSubject = { subjectName ->
                            viewModel.setTimerSubject(subjectName)
                            viewModel.selectTab(ActiveTab.STUDY_SPRINT)
                        }
                    )
                }

                ActiveTab.ANALYTICS -> {
                    AnalyticsStreaksView(
                        routines = allRoutines,
                        sprints = allSprints,
                        streakInfo = streakInfo
                    )
                }
            }
        }
    }
}
