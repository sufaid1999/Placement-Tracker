package com.example.data.repository

import com.example.data.db.DailyRoutineDao
import com.example.data.db.StudySprintDao
import com.example.data.model.DailyRoutineEntity
import com.example.data.model.StudySprintLog
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class PlacementRepository(
    private val routineDao: DailyRoutineDao,
    private val sprintDao: StudySprintDao
) {
    val allRoutines: Flow<List<DailyRoutineEntity>> = routineDao.getAllRoutines()
    val allSprints: Flow<List<StudySprintLog>> = sprintDao.getAllSprints()

    fun getRoutineForDate(date: String): Flow<DailyRoutineEntity?> = routineDao.getRoutineByDate(date)

    fun getSprintsForDate(date: String): Flow<List<StudySprintLog>> = sprintDao.getSprintsForDate(date)

    suspend fun saveRoutine(routine: DailyRoutineEntity) {
        routineDao.upsertRoutine(routine)
    }

    suspend fun toggleField(date: String, fieldKey: String) {
        val existing = routineDao.getRoutineByDateDirect(date) ?: DailyRoutineEntity(date = date)
        val updated = when (fieldKey) {
            "wakeUp430" -> existing.copy(wakeUp430 = !existing.wakeUp430)
            "study1Dsa" -> existing.copy(study1Dsa = !existing.study1Dsa)
            "study2SpringBoot" -> existing.copy(study2SpringBoot = !existing.study2SpringBoot)
            "freshReady" -> existing.copy(freshReady = !existing.freshReady)
            "collegeDeepStudy" -> existing.copy(collegeDeepStudy = !existing.collegeDeepStudy)
            "lunchFree" -> existing.copy(lunchFree = !existing.lunchFree)
            "powerSleep" -> existing.copy(powerSleep = !existing.powerSleep)
            "marketDbmsWater" -> existing.copy(marketDbmsWater = !existing.marketDbmsWater)
            "dinner" -> existing.copy(dinner = !existing.dinner)
            "funGame" -> existing.copy(funGame = !existing.funGame)
            "nightSleep" -> existing.copy(nightSleep = !existing.nightSleep)
            else -> existing
        }
        routineDao.upsertRoutine(updated)
    }

    suspend fun updateWaterGlasses(date: String, glasses: Int) {
        val existing = routineDao.getRoutineByDateDirect(date) ?: DailyRoutineEntity(date = date)
        routineDao.upsertRoutine(existing.copy(waterGlasses = glasses.coerceIn(0, 12)))
    }

    suspend fun addDsaProblemCount(date: String, countToAdd: Int) {
        val existing = routineDao.getRoutineByDateDirect(date) ?: DailyRoutineEntity(date = date)
        val newCount = (existing.dsaProblemsSolved + countToAdd).coerceAtLeast(0)
        routineDao.upsertRoutine(existing.copy(dsaProblemsSolved = newCount))
    }

    suspend fun updateNotes(date: String, notes: String) {
        val existing = routineDao.getRoutineByDateDirect(date) ?: DailyRoutineEntity(date = date)
        routineDao.upsertRoutine(existing.copy(notes = notes))
    }

    suspend fun addSubjectStudied(date: String, subjectName: String) {
        val existing = routineDao.getRoutineByDateDirect(date) ?: DailyRoutineEntity(date = date)
        val currentList = if (existing.subjectsStudied.isBlank()) {
            mutableListOf()
        } else {
            existing.subjectsStudied.split(",").map { it.trim() }.toMutableList()
        }
        if (!currentList.contains(subjectName)) {
            currentList.add(subjectName)
        }
        routineDao.upsertRoutine(existing.copy(subjectsStudied = currentList.joinToString(", ")))
    }

    suspend fun logSprint(sprint: StudySprintLog) {
        sprintDao.insertSprint(sprint)
        // Also update the daily routine with subjects and problems if applicable
        val existing = routineDao.getRoutineByDateDirect(sprint.date) ?: DailyRoutineEntity(date = sprint.date)
        val subjects = if (existing.subjectsStudied.isBlank()) {
            sprint.subject
        } else if (!existing.subjectsStudied.contains(sprint.subject)) {
            "${existing.subjectsStudied}, ${sprint.subject}"
        } else {
            existing.subjectsStudied
        }
        val newDsa = existing.dsaProblemsSolved + sprint.dsaProblemsSolved
        routineDao.upsertRoutine(existing.copy(subjectsStudied = subjects, dsaProblemsSolved = newDsa))
    }

    suspend fun deleteSprint(id: Long) {
        sprintDao.deleteSprint(id)
    }

    /**
     * Initializes default dates if table is empty or missing days.
     */
    suspend fun initializeDaysIfNeeded(daysCount: Int = 30) {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val calendar = Calendar.getInstance()
        val list = mutableListOf<DailyRoutineEntity>()

        for (i in 0 until daysCount) {
            val dateStr = dateFormat.format(calendar.time)
            val existing = routineDao.getRoutineByDateDirect(dateStr)
            if (existing == null) {
                // If it's today (i=0) or yesterday, provide default baseline state
                val isSampleDay = i in 1..4
                list.add(
                    DailyRoutineEntity(
                        date = dateStr,
                        wakeUp430 = isSampleDay,
                        study1Dsa = isSampleDay,
                        study2SpringBoot = isSampleDay && (i % 2 == 0),
                        freshReady = isSampleDay,
                        collegeDeepStudy = isSampleDay,
                        lunchFree = isSampleDay,
                        powerSleep = isSampleDay && (i % 2 != 0),
                        marketDbmsWater = isSampleDay,
                        dinner = isSampleDay,
                        funGame = isSampleDay,
                        nightSleep = isSampleDay,
                        waterGlasses = if (isSampleDay) 6 + (i % 3) else 0,
                        dsaProblemsSolved = if (isSampleDay) 4 + (i * 2) else 0,
                        subjectsStudied = if (isSampleDay) "DSA, Java / Spring Boot, DBMS" else ""
                    )
                )
            }
            calendar.add(Calendar.DAY_OF_YEAR, -1)
        }
        if (list.isNotEmpty()) {
            routineDao.insertAll(list)
        }
    }

    companion object {
        fun getTodayDate(): String {
            val format = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            return format.format(Date())
        }

        fun formatDateDisplay(dateStr: String): String {
            return try {
                val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                val outputFormat = SimpleDateFormat("EEE, MMM dd", Locale.getDefault())
                val date = inputFormat.parse(dateStr)
                if (date != null) outputFormat.format(date) else dateStr
            } catch (e: Exception) {
                dateStr
            }
        }
    }
}
