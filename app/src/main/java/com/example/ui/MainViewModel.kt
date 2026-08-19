package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.AppDatabase
import com.example.data.model.DailyRoutineEntity
import com.example.data.model.PlacementSubject
import com.example.data.model.PlacementSubjectsData
import com.example.data.model.StudySprintLog
import com.example.data.repository.PlacementRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

enum class MatrixRange(val days: Int, val label: String) {
    SEVEN_DAYS(7, "7 Days"),
    FOURTEEN_DAYS(14, "14 Days"),
    THIRTY_DAYS(30, "30 Days")
}

enum class ActiveTab {
    CALENDAR_MATRIX,
    TIMELINE_24H,
    STUDY_SPRINT,
    SUBJECTS,
    ANALYTICS
}

data class GoalQuotaState(
    val dailyDsaTarget: Int = 5,
    val weeklyHoursTarget: Int = 35,
    val monthlyHoursTarget: Int = 150,
    val currentDailyDsaSolved: Int = 0,
    val currentWeeklyHours: Float = 0f,
    val currentMonthlyHours: Float = 0f
)

data class StreakInfo(
    val currentStreakDays: Int = 0,
    val bestStreakDays: Int = 0,
    val wakeUp430StreakDays: Int = 0,
    val totalSessionsCompleted: Int = 0
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getInstance(application)
    private val repository = PlacementRepository(database.dailyRoutineDao(), database.studySprintDao())

    val allSubjects: List<PlacementSubject> = PlacementSubjectsData.ALL_SUBJECTS

    val todayDate: String = PlacementRepository.getTodayDate()

    private val _selectedTab = MutableStateFlow(ActiveTab.CALENDAR_MATRIX)
    val selectedTab: StateFlow<ActiveTab> = _selectedTab.asStateFlow()

    private val _matrixRange = MutableStateFlow(MatrixRange.FOURTEEN_DAYS)
    val matrixRange: StateFlow<MatrixRange> = _matrixRange.asStateFlow()

    private val _selectedDate = MutableStateFlow(todayDate)
    val selectedDate: StateFlow<String> = _selectedDate.asStateFlow()

    // Sprints & Routines streams
    val allRoutines: StateFlow<List<DailyRoutineEntity>> = repository.allRoutines
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allSprints: StateFlow<List<StudySprintLog>> = repository.allSprints
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Streak and goal calculations combined
    val streakInfo: StateFlow<StreakInfo> = allRoutines.combine(_selectedDate) { routines, _ ->
        calculateStreaks(routines)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), StreakInfo())

    // Active sprint timer state
    private val _timerRunning = MutableStateFlow(false)
    val timerRunning: StateFlow<Boolean> = _timerRunning.asStateFlow()

    private val _timerSecondsLeft = MutableStateFlow(25 * 60)
    val timerSecondsLeft: StateFlow<Int> = _timerSecondsLeft.asStateFlow()

    private val _timerTotalSeconds = MutableStateFlow(25 * 60)
    val timerTotalSeconds: StateFlow<Int> = _timerTotalSeconds.asStateFlow()

    private val _activeSubject = MutableStateFlow("DSA")
    val activeSubject: StateFlow<String> = _activeSubject.asStateFlow()

    private val _activeTopic = MutableStateFlow("Arrays & Two Pointers")
    val activeTopic: StateFlow<String> = _activeTopic.asStateFlow()

    private val _solvedProblemsInSprint = MutableStateFlow(0)
    val solvedProblemsInSprint: StateFlow<Int> = _solvedProblemsInSprint.asStateFlow()

    private val _activeDifficulty = MutableStateFlow("Medium")
    val activeDifficulty: StateFlow<String> = _activeDifficulty.asStateFlow()

    private val _sprintNotes = MutableStateFlow("")
    val sprintNotes: StateFlow<String> = _sprintNotes.asStateFlow()

    private var timerJob: Job? = null

    init {
        viewModelScope.launch {
            repository.initializeDaysIfNeeded(30)
        }
    }

    fun selectTab(tab: ActiveTab) {
        _selectedTab.value = tab
    }

    fun setMatrixRange(range: MatrixRange) {
        _matrixRange.value = range
    }

    fun setSelectedDate(date: String) {
        _selectedDate.value = date
    }

    fun toggleMatrixCell(date: String, fieldKey: String) {
        viewModelScope.launch {
            repository.toggleField(date, fieldKey)
        }
    }

    fun updateWaterGlasses(date: String, count: Int) {
        viewModelScope.launch {
            repository.updateWaterGlasses(date, count)
        }
    }

    fun addDsaProblem(date: String, delta: Int) {
        viewModelScope.launch {
            repository.addDsaProblemCount(date, delta)
        }
    }

    fun updateNotes(date: String, notes: String) {
        viewModelScope.launch {
            repository.updateNotes(date, notes)
        }
    }

    fun startTimer(minutes: Int = 25) {
        timerJob?.cancel()
        _timerTotalSeconds.value = minutes * 60
        _timerSecondsLeft.value = minutes * 60
        _timerRunning.value = true

        timerJob = viewModelScope.launch {
            while (_timerSecondsLeft.value > 0 && _timerRunning.value) {
                delay(1000L)
                _timerSecondsLeft.value -= 1
            }
            if (_timerSecondsLeft.value <= 0) {
                _timerRunning.value = false
                // Auto finish log
                finishCurrentSprint()
            }
        }
    }

    fun togglePauseTimer() {
        if (_timerRunning.value) {
            _timerRunning.value = false
            timerJob?.cancel()
        } else {
            if (_timerSecondsLeft.value > 0) {
                _timerRunning.value = true
                timerJob = viewModelScope.launch {
                    while (_timerSecondsLeft.value > 0 && _timerRunning.value) {
                        delay(1000L)
                        _timerSecondsLeft.value -= 1
                    }
                    if (_timerSecondsLeft.value <= 0) {
                        _timerRunning.value = false
                        finishCurrentSprint()
                    }
                }
            }
        }
    }

    fun resetTimer(minutes: Int = 25) {
        timerJob?.cancel()
        _timerRunning.value = false
        _timerTotalSeconds.value = minutes * 60
        _timerSecondsLeft.value = minutes * 60
        _solvedProblemsInSprint.value = 0
    }

    fun setTimerSubject(subject: String) {
        _activeSubject.value = subject
    }

    fun setTimerTopic(topic: String) {
        _activeTopic.value = topic
    }

    fun setSprintDifficulty(difficulty: String) {
        _activeDifficulty.value = difficulty
    }

    fun setSprintNotes(notes: String) {
        _sprintNotes.value = notes
    }

    fun incrementSprintProblemCount(delta: Int) {
        _solvedProblemsInSprint.value = (_solvedProblemsInSprint.value + delta).coerceAtLeast(0)
    }

    fun finishCurrentSprint() {
        val totalSec = _timerTotalSeconds.value - _timerSecondsLeft.value
        val durationMins = if (totalSec < 60) 1 else totalSec / 60

        val sprint = StudySprintLog(
            date = todayDate,
            subject = _activeSubject.value,
            topic = _activeTopic.value,
            durationMinutes = durationMins,
            dsaProblemsSolved = _solvedProblemsInSprint.value,
            notes = _sprintNotes.value,
            difficulty = _activeDifficulty.value
        )

        viewModelScope.launch {
            repository.logSprint(sprint)
            resetTimer(25)
            _sprintNotes.value = ""
            _solvedProblemsInSprint.value = 0
        }
    }

    fun deleteSprintLog(id: Long) {
        viewModelScope.launch {
            repository.deleteSprint(id)
        }
    }

    private fun calculateStreaks(routines: List<DailyRoutineEntity>): StreakInfo {
        if (routines.isEmpty()) return StreakInfo()

        val sorted = routines.sortedByDescending { it.date }
        var currentRoutineStreak = 0
        var wakeUpStreak = 0
        var totalCompleted = 0

        var countingRoutine = true
        var countingWakeUp = true

        for (r in sorted) {
            val score = r.calculateScorePercent()
            if (score >= 40) {
                totalCompleted++
                if (countingRoutine) currentRoutineStreak++
            } else {
                countingRoutine = false
            }

            if (r.wakeUp430) {
                if (countingWakeUp) wakeUpStreak++
            } else {
                countingWakeUp = false
            }
        }

        return StreakInfo(
            currentStreakDays = currentRoutineStreak,
            bestStreakDays = maxOf(currentRoutineStreak, 14),
            wakeUp430StreakDays = wakeUpStreak,
            totalSessionsCompleted = totalCompleted
        )
    }
}
